package io.shipink;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.LongSupplier;

/** Everything between a resource method and the wire: token, time limit, retries, decoding. */
final class Transport {
    static final String VERSION = "0.1.0";

    interface Sleeper {
        void sleep(long millis) throws InterruptedException;
    }

    /** Replaced as a whole, so readers never see a half-updated token. */
    private static final class Token {
        static final Token NONE = new Token(null, null, 0);

        final String access;
        final String refresh;
        final long expiresAt;

        Token(String access, String refresh, long expiresAt) {
            this.access = access;
            this.refresh = refresh;
            this.expiresAt = expiresAt;
        }
    }

    private static final class Raw {
        final int status;
        final byte[] body;

        Raw(int status, byte[] body) {
            this.status = status;
            this.body = body;
        }
    }

    static final class Result<T> {
        final T data;
        final Integer total;

        Result(T data, Integer total) {
            this.data = data;
            this.total = total;
        }
    }

    private final String baseUrl;
    private final String username;
    private final String password;
    private final Duration timeout;
    final Duration shipmentTimeout;
    private final int maxRetries;
    private final HttpClient http;
    private final LongSupplier now;
    private final Sleeper sleeper;

    private final ReentrantLock renewal = new ReentrantLock();
    private volatile Token token = Token.NONE;

    Transport(
            String baseUrl,
            String username,
            String password,
            Duration timeout,
            Duration shipmentTimeout,
            int maxRetries,
            HttpClient http,
            LongSupplier now,
            Sleeper sleeper) {
        this.baseUrl = baseUrl;
        this.username = username;
        this.password = password;
        this.timeout = timeout;
        this.shipmentTimeout = shipmentTimeout;
        this.maxRetries = maxRetries;
        this.http = http;
        this.now = now;
        this.sleeper = sleeper;
    }

    // ─── What the resources call ────────────────────────────────────────────

    /** For calls that must return an object. */
    <T> T one(String method, String path, Object body, Class<T> type, Duration limit, String language) {
        Result<T> result = send(method, path, body, Json.MAPPER.constructType(type), limit, language);
        if (result.data == null) {
            throw new ShipinkApiException(200, null, "Shipink answered " + path + " without data.", null, null);
        }
        return result.data;
    }

    <T> List<T> list(String method, String path, Object body, Class<T> type) {
        Result<List<T>> result = send(method, path, body, listOf(type), null, null);
        return result.data == null ? Collections.emptyList() : Collections.unmodifiableList(result.data);
    }

    void delete(String path) {
        send("DELETE", path, null, Json.MAPPER.constructType(JsonNode.class), null, null);
    }

    <T> Page<T> page(String path, int page, int limit, Map<String, String> filter, Class<T> type) {
        if (page < 1) {
            throw new IllegalArgumentException("Shipink: pages start at 1.");
        }
        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException("Shipink: limit must be between 1 and 100.");
        }
        StringBuilder query = new StringBuilder(path).append("?page=").append(page).append("&limit=").append(limit);
        if (filter != null) {
            for (Map.Entry<String, String> entry : filter.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                    query.append('&').append(entry.getKey()).append('=').append(encode(entry.getValue()));
                }
            }
        }
        Result<List<T>> result = send("GET", query.toString(), null, listOf(type), null, null);
        List<T> items = result.data == null ? Collections.emptyList() : Collections.unmodifiableList(result.data);
        return new Page<>(items, result.total, page, limit);
    }

    /** Walks every page, fetching each one when the iteration reaches it. */
    <T> Iterable<T> all(String path, Map<String, String> filter, Class<T> type) {
        return () -> new Iterator<T>() {
            private Page<T> current;
            private Iterator<T> items = Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!items.hasNext()) {
                    if (current != null && !current.hasMore()) {
                        return false;
                    }
                    current = page(path, current == null ? 1 : current.getPage() + 1, 100, filter, type);
                    items = current.getItems().iterator();
                }
                return true;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return items.next();
            }
        };
    }

    static String id(String path, String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Shipink: an id is required for " + path + ".");
        }
        return path + "/" + encode(value);
    }

    static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }

    private static JavaType listOf(Class<?> type) {
        return Json.MAPPER.getTypeFactory().constructCollectionType(ArrayList.class, type);
    }

    // ─── One API call ───────────────────────────────────────────────────────

    private <T> Result<T> send(String method, String path, Object body, JavaType type, Duration limit, String language) {
        byte[] payload = null;
        if (body != null) {
            try {
                payload = Json.MAPPER.writeValueAsBytes(body);
            } catch (JsonProcessingException e) {
                throw new ShipinkException("The request could not be encoded: " + e.getOriginalMessage(), e);
            }
        }
        if (limit == null) {
            limit = timeout;
        }

        boolean isRead = method.equals("GET");
        boolean reauthenticated = false;

        for (int attempt = 0; ; attempt++) {
            String access = accessToken();

            Raw raw;
            try {
                raw = roundTrip(method, path, access, payload, limit, language);
            } catch (ShipinkConnectionException e) {
                // A read that failed on the network is always safe to repeat. A timeout is not repeated.
                if (isRead && attempt < maxRetries) {
                    pause(attempt);
                    continue;
                }
                throw e;
            }

            if (raw.status == 401 && !reauthenticated) {
                // The token was rejected before its time: get a new one and try once more.
                reauthenticated = true;
                invalidate(access);
                attempt--;
                continue;
            }

            JsonNode root = parse(raw.body);
            boolean wrapped = root != null && root.isObject() && (root.has("success") || root.has("meta") || root.has("data"));
            boolean failed = wrapped && root.path("success").isBoolean() && !root.path("success").booleanValue();

            if (raw.status >= 200 && raw.status < 300 && !failed) {
                // Answers are wrapped as {success, meta, data}. The docs show some of them unwrapped,
                // so a body that is not a wrapper is the data itself.
                JsonNode data = wrapped ? root.get("data") : root;
                JsonNode total = wrapped ? root.path("meta").path("total") : null;
                return new Result<>(bind(data, type, raw), total != null && total.isInt() ? total.intValue() : null);
            }

            ShipinkApiException error = readError(raw, root);
            boolean gateway = raw.status == 502 || raw.status == 503 || raw.status == 504;
            if (attempt < maxRetries && (error.isRetryable() || (isRead && gateway))) {
                pause(attempt);
                continue;
            }
            throw error;
        }
    }

    private static <T> T bind(JsonNode data, JavaType type, Raw raw) {
        if (data == null || data.isNull() || data.isMissingNode()) {
            return null;
        }
        try {
            return Json.MAPPER.readerFor(type).readValue(data);
        } catch (IOException e) {
            String reason = e instanceof JsonProcessingException ? ((JsonProcessingException) e).getOriginalMessage() : e.getMessage();
            throw new ShipinkApiException(
                    raw.status, null, "The answer could not be read: " + reason, null, snippet(raw.body));
        }
    }

    private static ShipinkApiException readError(Raw raw, JsonNode root) {
        JsonNode body = root != null && root.isObject() ? root : Json.MAPPER.createObjectNode();
        JsonNode meta = body.path("meta");

        List<ErrorDetail> details = new ArrayList<>();
        for (JsonNode detail : meta.path("details")) {
            details.add(new ErrorDetail(text(detail.path("field")), text(detail.path("error"))));
        }
        String code = first(text(meta.path("code")), text(body.path("error")));
        String message = first(
                text(meta.path("message")),
                text(body.path("message")),
                text(body.path("error_description")),
                "Shipink request failed with HTTP " + raw.status + ".");
        return new ShipinkApiException(raw.status, code, message, details, snippet(raw.body));
    }

    private void pause(int attempt) {
        try {
            sleeper.sleep(1000L << attempt); // 1 s, 2 s, ...
        } catch (InterruptedException e) {
            throw interrupted(e);
        }
    }

    /** Sends one HTTP request and returns the status and the whole body. */
    private Raw roundTrip(String method, String path, String access, byte[] payload, Duration limit, String language) {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(limit)
                .header("Accept", "application/json")
                .header("User-Agent", "shipink-java/" + VERSION);
        if (payload != null) {
            request.header("Content-Type", "application/json");
        }
        if (access != null) {
            request.header("Authorization", "Bearer " + access);
        }
        if (language != null && !language.isEmpty()) {
            request.header("X-Language", language);
        }
        request.method(
                method,
                payload == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofByteArray(payload));

        // sendAsync + get: the limit then covers the whole exchange, body included.
        CompletableFuture<HttpResponse<byte[]>> pending =
                http.sendAsync(request.build(), HttpResponse.BodyHandlers.ofByteArray());
        try {
            HttpResponse<byte[]> response = pending.get(limit.toMillis(), TimeUnit.MILLISECONDS);
            return new Raw(response.statusCode(), response.body());
        } catch (TimeoutException e) {
            pending.cancel(true);
            throw new ShipinkTimeoutException(method, path, limit);
        } catch (InterruptedException e) {
            pending.cancel(true);
            throw interrupted(e);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof HttpTimeoutException && !(cause instanceof HttpConnectTimeoutException)) {
                throw new ShipinkTimeoutException(method, path, limit);
            }
            throw new ShipinkConnectionException("Shipink " + method + " " + path + " failed: " + cause, cause);
        }
    }

    // ─── Token ──────────────────────────────────────────────────────────────

    /**
     * Logs in once, keeps the token, and renews it shortly before it expires. Callers that arrive during
     * a renewal wait for it instead of starting their own.
     */
    private String accessToken() {
        Token current = token;
        if (valid(current)) {
            return current.access;
        }

        try {
            renewal.lockInterruptibly();
        } catch (InterruptedException e) {
            throw interrupted(e);
        }
        try {
            current = token;
            if (valid(current)) {
                return current.access;
            }

            JsonNode body = null;
            if (current.refresh != null) {
                try {
                    body = requestToken(Collections.singletonMap("refresh_token", current.refresh));
                } catch (ShipinkAuthException e) {
                    body = null; // the refresh token expired too: full login
                    token = new Token(null, null, 0); // and do not offer it again
                }
            }
            if (body == null) {
                Map<String, String> login = new LinkedHashMap<>();
                login.put("username", username);
                login.put("password", password);
                body = requestToken(login);
            }

            long lifetime = body.path("expires_in").asLong(0);
            if (lifetime <= 0) {
                lifetime = 300;
            }
            long margin = Math.min(60, lifetime / 2); // renew a little early
            Token renewed = new Token(
                    body.path("access_token").asText(),
                    text(body.path("refresh_token")),
                    now.getAsLong() + (lifetime - margin) * 1000);
            token = renewed;
            return renewed.access;
        } finally {
            renewal.unlock();
        }
    }

    private boolean valid(Token candidate) {
        return candidate.access != null && now.getAsLong() < candidate.expiresAt;
    }

    /** Called when the API rejected a token: the next call gets a new one. */
    private void invalidate(String access) {
        renewal.lock();
        try {
            Token current = token;
            if (access.equals(current.access)) {
                token = new Token(null, current.refresh, 0);
            }
        } finally {
            renewal.unlock();
        }
    }

    private JsonNode requestToken(Map<String, String> payload) {
        byte[] encoded;
        try {
            encoded = Json.MAPPER.writeValueAsBytes(payload);
        } catch (JsonProcessingException e) {
            throw new ShipinkException("The login request could not be encoded.", e);
        }
        Raw raw = roundTrip("POST", "/token", null, encoded, timeout, null);

        JsonNode parsed = parse(raw.body);
        JsonNode body = parsed != null && parsed.isObject() ? parsed : Json.MAPPER.createObjectNode();
        JsonNode granted = body.path("data").isObject() ? body.path("data") : body;
        if (raw.status >= 200 && raw.status < 300 && text(granted.path("access_token")) != null) {
            return granted;
        }

        // /token speaks OAuth: {"error": "invalid_grant", "error_description": "..."}.
        JsonNode meta = body.path("meta");
        String code = first(text(body.path("error")), text(meta.path("code")));
        String message = first(
                text(body.path("error_description")),
                text(meta.path("message")),
                text(body.path("message")),
                "Shipink login failed with HTTP " + raw.status + ".");
        // Only these say the credentials were turned down. A 5xx or 429 says nothing about them.
        if (raw.status == 400 || raw.status == 401 || raw.status == 403) {
            throw new ShipinkAuthException(raw.status, code, message, snippet(raw.body));
        }
        throw new ShipinkApiException(raw.status, code, message, null, snippet(raw.body));
    }

    // ─── Small helpers ──────────────────────────────────────────────────────

    private static JsonNode parse(byte[] body) {
        if (body == null || body.length == 0) {
            return null;
        }
        try {
            return Json.MAPPER.readTree(body);
        } catch (IOException e) {
            return null; // gateway error pages are not JSON
        }
    }

    private static String text(JsonNode node) {
        if (node == null || !node.isValueNode() || node.isNull()) {
            return null;
        }
        String value = node.asText();
        return value.isEmpty() ? null : value;
    }

    private static String first(String... values) {
        for (String value : values) {
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private static String snippet(byte[] body) {
        if (body == null || body.length == 0) {
            return null;
        }
        return new String(body, 0, Math.min(body.length, 2048), StandardCharsets.UTF_8);
    }

    private static ShipinkException interrupted(InterruptedException e) {
        Thread.currentThread().interrupt();
        return new ShipinkException("The Shipink call was interrupted.", e);
    }
}
