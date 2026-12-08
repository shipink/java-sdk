package io.shipink;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/** A local HTTP server that plays Shipink, with a clock and a sleep the tests control. */
final class FakeApi implements AutoCloseable {
    static final class Call {
        final String method;
        final String path;
        final String token;
        final String body;
        final String language;

        Call(String method, String path, String token, String body, String language) {
            this.method = method;
            this.path = path;
            this.token = token;
            this.body = body;
            this.language = language;
        }
    }

    static final class Answer {
        /** Makes the server drop the connection without answering. */
        static final Answer DROP = new Answer(-1, "");

        final int status;
        final String body;

        Answer(int status, String body) {
            this.status = status;
            this.body = body;
        }
    }

    static Answer answer(int status, String body) {
        return new Answer(status, body);
    }

    final List<Call> calls = Collections.synchronizedList(new ArrayList<>());
    final List<Long> delays = Collections.synchronizedList(new ArrayList<>());
    volatile long now = 1_000_000;
    volatile long latencyMillis;
    volatile Function<Call, Answer> handler;
    /** Answers /token; null (or a null answer) means "issue the next token". */
    volatile Function<Call, Answer> token;

    private final AtomicInteger issued = new AtomicInteger();
    private final HttpServer server;
    private final ExecutorService executor = Executors.newCachedThreadPool();

    FakeApi(Function<Call, Answer> handler) {
        this.handler = handler;
        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
        server.createContext("/", this::serve);
        server.setExecutor(executor);
        server.start();
    }

    Shipink.Builder builder() {
        return Shipink.builder("user@example.com", "secret")
                .baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/")
                .timeout(Duration.ofSeconds(10))
                .clock(() -> now)
                .sleeper(delays::add);
    }

    Shipink client() {
        return builder().build();
    }

    List<Call> apiCalls() {
        synchronized (calls) {
            return calls.stream().filter(c -> !c.path.equals("/token")).collect(Collectors.toList());
        }
    }

    List<Call> tokenCalls() {
        synchronized (calls) {
            return calls.stream().filter(c -> c.path.equals("/token")).collect(Collectors.toList());
        }
    }

    private void serve(HttpExchange exchange) throws IOException {
        try {
            String authorization = exchange.getRequestHeaders().getFirst("Authorization");
            byte[] body = exchange.getRequestBody().readAllBytes();
            Call call = new Call(
                    exchange.getRequestMethod(),
                    exchange.getRequestURI().getRawPath()
                            + (exchange.getRequestURI().getRawQuery() == null
                                    ? ""
                                    : "?" + exchange.getRequestURI().getRawQuery()),
                    authorization == null ? null : authorization.replace("Bearer ", ""),
                    body.length == 0 ? null : new String(body, StandardCharsets.UTF_8),
                    exchange.getRequestHeaders().getFirst("X-Language"));
            calls.add(call);
            if (latencyMillis > 0) {
                Thread.sleep(latencyMillis);
            }

            Answer answer;
            if (call.path.equals("/token")) {
                answer = token == null ? null : token.apply(call);
                if (answer == null) {
                    int n = issued.incrementAndGet();
                    answer = new Answer(
                            200,
                            "{\"access_token\":\"access-" + n + "\",\"refresh_token\":\"refresh-" + n
                                    + "\",\"expires_in\":3600}");
                }
            } else {
                answer = handler.apply(call);
            }
            if (answer == Answer.DROP) {
                return; // closing the exchange without an answer breaks the connection
            }

            byte[] out = answer.body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(answer.status, out.length == 0 ? -1 : out.length);
            if (out.length > 0) {
                exchange.getResponseBody().write(out);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            exchange.close();
        }
    }

    @Override
    public void close() {
        server.stop(0);
        executor.shutdownNow();
    }
}
