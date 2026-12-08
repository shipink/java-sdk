package io.shipink;

import static io.shipink.FakeApi.answer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import io.shipink.FakeApi.Answer;
import io.shipink.FakeApi.Call;
import io.shipink.model.AddressBookEntry;
import io.shipink.model.Card;
import io.shipink.model.Customer;
import io.shipink.model.Order;
import io.shipink.model.OrderCreateRequest;
import io.shipink.model.OrderItem;
import io.shipink.model.Package;
import io.shipink.model.Phone;
import io.shipink.model.Rate;
import io.shipink.model.Shipment;
import io.shipink.model.ShipmentCreateRequest;
import io.shipink.model.ShipmentLabel;
import io.shipink.model.Tracking;
import io.shipink.model.TrackingStatusCode;
import io.shipink.model.Warehouse;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ShipinkTest {
    private static final String ONE_ORDER =
            "{\"success\":true,\"meta\":{\"status\":200},\"data\":{\"id\":\"fF3jGNEosBXM\",\"status\":\"created\"}}";
    private static final String ONE_SHIPMENT = "{\"success\":true,\"data\":{\"id\":\"17ebb574\",\"tracking\":{\"id\":\"SP123\"}}}";

    private FakeApi api;

    private FakeApi api(Function<Call, Answer> handler) {
        api = new FakeApi(handler);
        return api;
    }

    private static Function<Call, Answer> always(int status, String body) {
        return call -> answer(status, body);
    }

    private static ShipmentCreateRequest newShipment() {
        return new ShipmentCreateRequest()
                .setOrderId("Nc220IyHvpV_")
                .setCarrierServiceId("aras_standart")
                .setCarrierAccountId("efd4158f")
                .setWarehouseId("b4213a03")
                .setPackages(List.of(new Package().setWeight(1.0).setWeightUnit("kg")));
    }

    @AfterEach
    void stop() {
        if (api != null) {
            api.close();
        }
    }

    // ─── Signing in ─────────────────────────────────────────────────────────

    @Test
    void signsInOnTheFirstCallAndReusesTheToken() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();

        assertEquals("fF3jGNEosBXM", shipink.orders().get("a").getId());
        shipink.orders().get("b");

        assertEquals(1, api.tokenCalls().size());
        assertEquals("{\"username\":\"user@example.com\",\"password\":\"secret\"}", api.tokenCalls().get(0).body);
        assertNull(api.tokenCalls().get(0).token);
        assertEquals(List.of("access-1", "access-1"), tokens(api.apiCalls()));
    }

    @Test
    void concurrentCallsShareOneLogin() throws Exception {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        api.latencyMillis = 20;

        ExecutorService pool = Executors.newFixedThreadPool(25);
        try {
            List<Callable<Order>> tasks = new ArrayList<>();
            for (int i = 0; i < 25; i++) {
                String id = "o" + i;
                tasks.add(() -> shipink.orders().get(id));
            }
            for (Future<Order> future : pool.invokeAll(tasks)) {
                assertEquals("fF3jGNEosBXM", future.get().getId());
            }
        } finally {
            pool.shutdownNow();
        }

        assertEquals(1, api.tokenCalls().size());
        assertEquals(Set.of("access-1"), new HashSet<>(tokens(api.apiCalls())));
    }

    @Test
    void renewsWithTheRefreshTokenShortlyBeforeExpiry() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();

        shipink.orders().get("a");
        api.now += (3600 - 61) * 1000L;
        shipink.orders().get("b");
        assertEquals(1, api.tokenCalls().size());

        api.now += 2000;
        shipink.orders().get("c");
        assertEquals(2, api.tokenCalls().size());
        assertEquals("{\"refresh_token\":\"refresh-1\"}", api.tokenCalls().get(1).body);
        assertEquals("access-2", api.apiCalls().get(2).token);
    }

    @Test
    void fallsBackToLoginWhenTheRefreshTokenIsRejected() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        shipink.orders().get("a");

        api.token = call -> call.body.contains("refresh_token") ? answer(401, "{\"error\":\"invalid_grant\"}") : null;
        api.now += 2 * 3600 * 1000L;
        shipink.orders().get("b");

        assertEquals(3, api.tokenCalls().size());
        assertTrue(api.tokenCalls().get(2).body.contains("password"));
        assertEquals("access-2", api.apiCalls().get(1).token);
    }

    @Test
    void aRejectedTokenIsRenewedAndTheRequestSentOnceMore() {
        Shipink shipink =
                api(call -> "access-1".equals(call.token) ? answer(401, "") : answer(200, ONE_ORDER)).client();

        assertEquals("fF3jGNEosBXM", shipink.orders().get("a").getId());
        assertEquals(List.of("access-1", "access-2"), tokens(api.apiCalls()));
        assertTrue(api.delays.isEmpty());
    }

    @Test
    void aSecond401IsAnError() {
        Shipink shipink = api(always(401, "")).client();

        ShipinkApiException error = assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));

        assertEquals(401, error.getStatus());
        assertNull(error.getCode());
        assertEquals(2, api.apiCalls().size());
    }

    @Test
    void wrongCredentialsAreAnAuthError() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        api.token = call -> answer(401, "{\"error\":\"invalid_grant\",\"error_description\":\"Invalid user credentials\"}");

        ShipinkAuthException error = assertThrows(ShipinkAuthException.class, () -> shipink.orders().get("a"));

        assertEquals("invalid_grant", error.getCode());
        assertEquals("Invalid user credentials", error.getMessage());
        assertEquals(401, error.getStatus());
        assertTrue(api.apiCalls().isEmpty());
    }

    @Test
    void aLoginServiceThatIsDownIsNotAnAuthError() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        api.token = call -> answer(503, "<html>Service Unavailable</html>");

        ShipinkApiException error = assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));

        assertFalse(error instanceof ShipinkAuthException);
        assertEquals(503, error.getStatus());
    }

    @Test
    void aFailingRefreshIsNotMistakenForAnExpiredOne() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        shipink.orders().get("a");

        api.token = call -> answer(502, "");
        api.now += 2 * 3600 * 1000L;
        ShipinkApiException error = assertThrows(ShipinkApiException.class, () -> shipink.orders().get("b"));
        assertEquals(502, error.getStatus());
        assertEquals(2, api.tokenCalls().size()); // login, failed refresh; no second login

        // The refresh token is still good once the service is back.
        api.token = null;
        shipink.orders().get("c");
        assertEquals("{\"refresh_token\":\"refresh-1\"}", api.tokenCalls().get(2).body);
    }

    @Test
    void aRejectedRefreshTokenIsNotOfferedAgain() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        shipink.orders().get("a");

        api.token = call -> answer(401, "{\"error\":\"invalid_grant\"}");
        api.now += 2 * 3600 * 1000L;
        assertThrows(ShipinkAuthException.class, () -> shipink.orders().get("b"));
        assertThrows(ShipinkAuthException.class, () -> shipink.orders().get("c"));

        assertEquals(4, api.tokenCalls().size()); // login; refresh + login; login only
        assertTrue(api.tokenCalls().get(3).body.contains("password"));
    }

    @Test
    void aTokenWithoutALifetimeIsStillRenewed() {
        Shipink shipink = api(always(200, ONE_ORDER)).client();
        api.token = call -> answer(200, "{\"data\":{\"access_token\":\"wrapped\"}}");

        shipink.orders().get("a");
        assertEquals("wrapped", api.apiCalls().get(0).token);
        api.now += 241 * 1000L; // 300 s default, renewed 60 s early
        shipink.orders().get("b");
        assertEquals(2, api.tokenCalls().size());
    }

    // ─── Reading answers ────────────────────────────────────────────────────

    @Test
    void readsWrappedAndBareAnswers() {
        Shipink shipink = api(call -> call.path.startsWith("/orders")
                        ? answer(200, "{\"id\":\"bare\",\"price\":12.5,\"unknown_field\":{\"x\":1}}")
                        : answer(200, ONE_SHIPMENT))
                .client();

        Order order = shipink.orders().get("a");
        assertEquals("bare", order.getId());
        assertEquals(12.5, order.getPrice());

        Shipment shipment = shipink.shipments().get("b");
        assertEquals("SP123", shipment.getTracking().getId());
    }

    @Test
    void readsDatesLeniently() {
        Shipink shipink = api(always(
                        200,
                        "{\"data\":{\"id\":\"w\",\"default\":true,\"created_at\":\"2026-03-04T10:15:30.5+03:00\","
                                + "\"updated_at\":\"0001-01-01T00:00:00Z\",\"deleted_at\":\"\"}}"))
                .client();

        Warehouse warehouse = shipink.warehouses().get("w");

        assertEquals(Instant.parse("2026-03-04T07:15:30.500Z"), warehouse.getCreatedAt());
        assertNull(warehouse.getUpdatedAt());
        assertNull(warehouse.getDeletedAt());
        assertTrue(warehouse.isDefault());
    }

    @Test
    void readsATracking() {
        Shipink shipink = api(always(
                        200,
                        "{\"success\":true,\"data\":{\"id\":\"SP123\",\"shipment_id\":\"s1\",\"status\":{\"code\":\"in-transit\","
                                + "\"date\":\"2026-03-04T10:00:00Z\",\"carrier\":{\"code\":\"12\"}},\"history\":[{\"code\":\"pending\"},"
                                + "{\"code\":\"in-transit\",\"location\":\"Maltepe\"}]}}"))
                .client();

        Tracking tracking = shipink.trackings().get("SP 1/2");

        assertEquals("/trackings/SP%201%2F2", api.apiCalls().get(0).path);
        assertEquals(TrackingStatusCode.IN_TRANSIT, tracking.getStatus().getCode());
        assertEquals("12", tracking.getStatus().getCarrier().getCode());
        assertEquals(2, tracking.getHistory().size());
        assertEquals("Maltepe", tracking.getHistory().get(1).getLocation());
    }

    @Test
    void keepsUndocumentedShipmentFields() throws Exception {
        Shipink shipink = api(always(
                        200,
                        "{\"data\":{\"id\":\"s\",\"customs\":{\"incoterm\":\"DDP\",\"eori\":\"X1\"},\"document\":{\"labels\":"
                                + "[{\"process\":\"ready\",\"pdf\":\"https://x/l.pdf\"},{\"process\":\"pending\"}],"
                                + "\"etgb_form\":{\"url\":\"https://x/e.pdf\"},\"proforma\":{\"url\":\"p\"}}}}"))
                .client();

        Shipment shipment = shipink.shipments().get("s");

        assertEquals("DDP", shipment.getCustoms().getIncoterm());
        assertEquals("X1", shipment.getCustoms().getOther().get("eori").asText());
        List<ShipmentLabel> labels = shipment.getDocument().getLabels();
        assertTrue(labels.get(0).isReady());
        assertFalse(labels.get(1).isReady());
        assertEquals("https://x/e.pdf", shipment.getDocument().getEtgbForm().getUrl());
        assertEquals("p", shipment.getDocument().getProforma().get("url").asText());

        JsonNode written = Json.MAPPER.valueToTree(shipment.getCustoms());
        assertEquals("DDP", written.get("incoterm").asText());
        assertFalse(written.has("other"));
    }

    @Test
    void anAnswerWithoutDataIsAnErrorWhereAnObjectIsExpected() {
        Shipink shipink = api(always(200, "{\"success\":true,\"meta\":{\"message\":\"ok\"}}")).client();

        assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));
        assertTrue(shipink.carriers().list().isEmpty());
        shipink.orders().delete("a");
        assertEquals("DELETE", api.apiCalls().get(2).method);
    }

    @Test
    void deleteAcceptsAnEmptyAnswer() {
        Shipink shipink = api(always(204, "")).client();

        shipink.shipments().delete("s1");

        assertEquals("/shipments/s1", api.apiCalls().get(0).path);
    }

    // ─── Lists ──────────────────────────────────────────────────────────────

    @Test
    void listsOnePage() {
        Shipink shipink = api(always(200, "{\"success\":true,\"meta\":{\"total\":21},\"data\":[{\"id\":\"c1\",\"default\":true},{\"id\":\"c2\"}]}"))
                .client();

        Page<Card> page = shipink.cards().list(2, 2);

        assertEquals("/cards?page=2&limit=2", api.apiCalls().get(0).path);
        assertEquals(List.of("c1", "c2"), page.getItems().stream().map(Card::getId).collect(Collectors.toList()));
        assertEquals(21, page.getTotal());
        assertTrue(page.hasMore());
        assertTrue(page.getItems().get(0).isDefault());
        assertNull(page.getItems().get(1).isDefault());

        shipink.cards().list();
        assertEquals("/cards?page=1&limit=10", api.apiCalls().get(1).path);
    }

    @Test
    void hasMoreWithoutATotalDependsOnAFullPage() {
        Shipink shipink = api(always(200, "[{\"id\":\"a\"},{\"id\":\"b\"}]")).client();

        assertTrue(shipink.orders().list(1, 2).hasMore());
        assertFalse(shipink.orders().list(1, 3).hasMore());
        assertNull(shipink.orders().list(1, 3).getTotal());
    }

    @Test
    void allWalksEveryPageLazily() {
        Shipink shipink = api(call -> {
                    int count = call.path.contains("page=1&") ? 100 : 50;
                    String items = String.join(",", java.util.Collections.nCopies(count, "{\"id\":\"x\"}"));
                    return answer(200, "{\"success\":true,\"meta\":{\"total\":150},\"data\":[" + items + "]}");
                })
                .client();

        Iterator<Order> orders = shipink.orders().all().iterator();
        assertTrue(api.apiCalls().isEmpty());
        orders.next();
        assertEquals(1, api.apiCalls().size());

        int seen = 1;
        while (orders.hasNext()) {
            orders.next();
            seen++;
        }
        assertEquals(150, seen);
        assertEquals(2, api.apiCalls().size());
        assertEquals("/orders?page=2&limit=100", api.apiCalls().get(1).path);
    }

    @Test
    void rejectsPagesOutOfRangeWithoutCalling() {
        Shipink shipink = api(always(200, "[]")).client();

        assertThrows(IllegalArgumentException.class, () -> shipink.orders().list(0, 10));
        assertThrows(IllegalArgumentException.class, () -> shipink.orders().list(1, 101));
        assertThrows(IllegalArgumentException.class, () -> shipink.orders().get(""));
        assertTrue(api.calls.isEmpty());
    }

    @Test
    void filtersAddressesAndCarrierServices() {
        Shipink shipink = api(always(200, "{\"success\":true,\"data\":[]}")).client();

        Page<AddressBookEntry> page =
                shipink.addresses().list(new AddressFilter().name("Ali Yılmaz").email("a+b@example.com"), 1, 20);
        shipink.carrierServices().list("sendeo");
        shipink.carrierServices().list();

        assertFalse(page.hasMore());
        assertEquals(
                "/addresses?page=1&limit=20&name=Ali%20Y%C4%B1lmaz&email=a%2Bb%40example.com", api.apiCalls().get(0).path);
        assertEquals("/carrier-services?carrier_id=sendeo", api.apiCalls().get(1).path);
        assertEquals("/carrier-services", api.apiCalls().get(2).path);
    }

    // ─── Writing ────────────────────────────────────────────────────────────

    @Test
    void sendsRequestsInTheApisOwnShape() throws Exception {
        Shipink shipink = api(always(200, ONE_ORDER)).client();

        shipink.orders()
                .create(new OrderCreateRequest()
                        .setCustomer(new Customer().setName("Ali Yılmaz").setPhone(new Phone().setMain("905321234567")))
                        .setItems(List.of(new OrderItem().setName("T-Shirt").setQuantity(2).setPrice(299.9).setHsCode("6109")))
                        .setCurrency("TRY")
                        .setPrice(599.8)
                        .setPlacedAt(Instant.parse("2026-03-04T10:15:30Z")));

        Call call = api.apiCalls().get(0);
        assertEquals("POST", call.method);
        assertEquals(
                Json.MAPPER.readTree("{\"customer\":{\"name\":\"Ali Yılmaz\",\"phone\":{\"main\":\"905321234567\"}},"
                        + "\"items\":[{\"name\":\"T-Shirt\",\"quantity\":2,\"price\":299.9,\"hs_code\":\"6109\"}],"
                        + "\"currency\":\"TRY\",\"price\":599.8,\"placed_at\":\"2026-03-04T10:15:30Z\"}"),
                Json.MAPPER.readTree(call.body));
    }

    @Test
    void createsAShipmentWithTheLabelLanguageAsAHeader() throws Exception {
        Shipink shipink = api(always(200, ONE_SHIPMENT)).client();

        Shipment shipment = shipink.shipments().create(newShipment().setLabelLanguage("en").setCreateInvoice(false));

        assertEquals("SP123", shipment.getTracking().getId());
        Call call = api.apiCalls().get(0);
        assertEquals("en", call.language);
        assertEquals(
                Json.MAPPER.readTree("{\"order_id\":\"Nc220IyHvpV_\",\"carrier_service_id\":\"aras_standart\","
                        + "\"carrier_account_id\":\"efd4158f\",\"warehouse_id\":\"b4213a03\","
                        + "\"packages\":[{\"weight\":1.0,\"weight_unit\":\"kg\"}],\"create_invoice\":false}"),
                Json.MAPPER.readTree(call.body));
    }

    @Test
    void rateHelpers() {
        Shipink shipink = api(always(
                        200,
                        "{\"success\":true,\"data\":[{\"id\":\"r1\",\"carrier_account_id\":\"acc\",\"carrier_degraded\":true,"
                                + "\"carrier_service\":{\"id\":\"aras_standart\",\"price\":0,\"provider\":\"user\"}},"
                                + "{\"id\":\"r2\",\"carrier_service\":{\"price\":84.5,\"provider\":\"shipink\",\"charge_try\":101.4,"
                                + "\"delivery_time\":48}}]}"))
                .client();

        List<Rate> rates = shipink.rates().calculate(new io.shipink.model.RateRequest().setWarehouseId("w"));

        assertFalse(rates.get(0).hasPrice());
        assertFalse(rates.get(0).requiresCard());
        assertTrue(rates.get(0).getCarrierDegraded());
        assertTrue(rates.get(1).hasPrice());
        assertTrue(rates.get(1).requiresCard());
        assertEquals(101.4, rates.get(1).getCarrierService().getChargeTry());
        assertEquals(48, rates.get(1).getCarrierService().getDeliveryTime());
        assertEquals("{\"warehouse_id\":\"w\"}", api.apiCalls().get(0).body);
    }

    // ─── Errors and retries ─────────────────────────────────────────────────

    @Test
    void anApiErrorCarriesCodeDetailsAndTheCarrierMessage() {
        Shipink shipink = api(always(
                        400,
                        "{\"success\":false,\"meta\":{\"status\":400,\"code\":\"INVALID_INPUT\",\"message\":\"Geçersiz istek\","
                                + "\"details\":[{\"field\":\"packages[0].weight\",\"error\":\"required\"},"
                                + "{\"field\":\"carrier_error\",\"error\":\"Alıcı adresi bulunamadı\"}]}}"))
                .client();

        ShipinkApiException error =
                assertThrows(ShipinkApiException.class, () -> shipink.shipments().create(newShipment()));

        assertEquals(400, error.getStatus());
        assertEquals(ErrorCode.INVALID_INPUT, error.getCode());
        assertEquals("Geçersiz istek", error.getMessage());
        assertEquals(2, error.getDetails().size());
        assertEquals("packages[0].weight", error.getDetails().get(0).getField());
        assertEquals("Alıcı adresi bulunamadı", error.getCarrierError());
        assertTrue(error.getBody().contains("INVALID_INPUT"));
        assertFalse(error.isRetryable());
        assertEquals(1, api.apiCalls().size());
    }

    @Test
    void successFalseIsAnErrorEvenWithHttp200() {
        Shipink shipink =
                api(always(200, "{\"success\":false,\"meta\":{\"code\":\"NOT_FOUND\",\"message\":\"yok\"}}")).client();

        ShipinkApiException error = assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));

        assertEquals(ErrorCode.NOT_FOUND, error.getCode());
        assertNull(error.getCarrierError());
    }

    @Test
    void shipmentCreationIsRepeatedOnlyWhenTheApiSaysNothingHappened() {
        Iterator<Answer> answers = Arrays.asList(
                        answer(503, "{\"success\":false,\"meta\":{\"code\":\"CARRIER_UNAVAILABLE\",\"message\":\"down\"}}"),
                        answer(504, "{\"success\":false,\"meta\":{\"code\":\"SHIPMENT_CARRIER_REQUEST_TIMEOUT\"}}"),
                        answer(200, ONE_SHIPMENT))
                .iterator();
        Shipink shipink = api(call -> answers.next()).client();

        assertEquals("17ebb574", shipink.shipments().create(newShipment()).getId());
        assertEquals(3, api.apiCalls().size());
        assertEquals(List.of(1000L, 2000L), api.delays);
    }

    @Test
    void writesAreNotRepeatedOnGatewayErrors() {
        Shipink shipink = api(always(502, "<html>Bad Gateway</html>")).client();

        ShipinkApiException error =
                assertThrows(ShipinkApiException.class, () -> shipink.shipments().create(newShipment()));

        assertEquals(502, error.getStatus());
        assertEquals("Shipink request failed with HTTP 502.", error.getMessage());
        assertEquals(1, api.apiCalls().size());
    }

    @Test
    void readsAreRepeatedOnGatewayErrorsUpToTheLimit() {
        AtomicInteger n = new AtomicInteger();
        Shipink shipink = api(call -> n.incrementAndGet() < 3 ? answer(503, "") : answer(200, ONE_ORDER)).client();
        assertEquals("fF3jGNEosBXM", shipink.orders().get("a").getId());
        assertEquals(List.of(1000L, 2000L), api.delays);

        api.handler = always(504, "");
        ShipinkApiException error = assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));
        assertEquals(504, error.getStatus());
        assertEquals(6, api.apiCalls().size());
    }

    @Test
    void maxRetriesZeroTurnsRepeatingOff() {
        Shipink shipink = api(always(503, "")).builder().maxRetries(0).build();

        assertThrows(ShipinkApiException.class, () -> shipink.orders().get("a"));
        assertEquals(1, api.apiCalls().size());
    }

    @Test
    void readsAreRepeatedOnNetworkErrorsAndWritesAreNot() {
        AtomicInteger n = new AtomicInteger();
        Shipink shipink = api(call -> n.incrementAndGet() == 1 ? Answer.DROP : answer(200, ONE_ORDER)).client();
        assertEquals("fF3jGNEosBXM", shipink.orders().get("a").getId());
        assertEquals(2, api.apiCalls().size());

        api.handler = call -> Answer.DROP;
        assertThrows(ShipinkConnectionException.class, () -> shipink.shipments().create(newShipment()));
        assertEquals(3, api.apiCalls().size());
    }

    @Test
    void aTimeoutIsNotRepeated() {
        Shipink shipink = api(always(200, ONE_ORDER)).builder().timeout(Duration.ofMillis(300)).build();
        shipink.orders().get("warm-up"); // signs in
        api.latencyMillis = 1500;

        ShipinkTimeoutException error = assertThrows(ShipinkTimeoutException.class, () -> shipink.orders().get("a"));

        assertEquals(Duration.ofMillis(300), error.getTimeout());
        assertTrue(error.getMessage().contains("may still have been processed"));
        assertEquals(2, api.apiCalls().size());
        assertTrue(api.delays.isEmpty());
    }

    @Test
    void shipmentCreationHasItsOwnTimeLimit() {
        Shipink shipink = api(always(200, ONE_SHIPMENT))
                .builder()
                .timeout(Duration.ofMillis(300))
                .shipmentTimeout(Duration.ofSeconds(10))
                .build();
        shipink.shipments().get("warm-up"); // signs in
        api.latencyMillis = 700;

        assertEquals("17ebb574", shipink.shipments().create(newShipment()).getId());
    }

    // ─── Options ────────────────────────────────────────────────────────────

    @Test
    void validatesItsOptions() {
        assertThrows(IllegalArgumentException.class, () -> Shipink.builder("", "x"));
        assertThrows(IllegalArgumentException.class, () -> Shipink.builder("x", null));
        assertThrows(IllegalArgumentException.class, () -> Shipink.builder("u", "p").timeout(Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> Shipink.builder("u", "p").maxRetries(-1));
        assertEquals("https://api.dev.shipink.io", Environment.TEST.getBaseUrl());
        Shipink.create("u", "p"); // builds without calling anything
    }

    private static List<String> tokens(List<Call> calls) {
        return calls.stream().map(c -> c.token).collect(Collectors.toList());
    }
}
