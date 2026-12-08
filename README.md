# Shipink Java SDK

Java client for the [Shipink API](https://docs.shipink.io/api): orders, rates, shipments and labels, tracking, warehouses and carriers.

- Signs in for you, keeps the token and renews it before it expires.
- Typed requests and answers, built with chained setters.
- Uses the JDK's own `java.net.http.HttpClient`. One dependency: Jackson.
- Needs Java 11 or newer.

## Install

Maven:

```xml
<dependency>
  <groupId>io.shipink</groupId>
  <artifactId>shipink-java</artifactId>
  <version>0.1.0</version>
</dependency>
```

Gradle:

```
implementation "io.shipink:shipink-java:0.1.0"
```

## Quick start

Build against the **test** environment first ([sign up](https://app.dev.shipink.io/signup)). Real cards do not work there; use the test cards from the docs.

```java
Shipink shipink = Shipink.builder(System.getenv("SHIPINK_USERNAME"), System.getenv("SHIPINK_PASSWORD"))
        .environment(Environment.TEST)
        .build();

// 1. The warehouse you ship from
Warehouse warehouse = shipink.warehouses().list().getItems().get(0);

// 2. The order
Order order = shipink.orders()
        .create(new OrderCreateRequest()
                .setCustomer(new Customer()
                        .setName("Ali Yılmaz")
                        .setPhone(new Phone().setMain("905321234567"))
                        .setEmail(new Email().setMain("ali@example.com"))
                        .setAddress(new Address()
                                .setStreet("Örnek Sokak No:1")
                                .setCity("Maltepe")
                                .setState("İstanbul")
                                .setZip("34857")
                                .setCountryCode("TR")))
                .setItems(List.of(new OrderItem().setName("T-Shirt").setQuantity(2).setPrice(299.90)))
                .setCurrency("TRY")
                .setPrice(599.80));

// 3. Prices
List<Package> packages = List.of(Package.of(1, 20, 15, 10)); // kg, cm
List<Rate> rates = shipink.rates()
        .calculate(new RateRequest()
                .setWarehouseId(warehouse.getId())
                .setRecipient(List.of(new RateRecipient()
                        .setCity("Maltepe")
                        .setState("İstanbul")
                        .setZip("34857")
                        .setCountryCode("TR")))
                .setPackages(packages));
Rate rate = rates.stream()
        .filter(Rate::hasPrice)
        .min(Comparator.comparing(r -> r.getCarrierService().getPrice()))
        .orElseThrow(() -> new IllegalStateException("No carrier has a price for this route"));

// 4. The shipment and its label
ShipmentCreateRequest request = new ShipmentCreateRequest()
        .setOrderId(order.getId())
        .setCarrierServiceId(rate.getCarrierService().getId())
        .setCarrierAccountId(rate.getCarrierAccountId())
        .setWarehouseId(warehouse.getId())
        .setPackages(packages)
        .setLabelLanguage("tr");
if (rate.requiresCard()) { // Shipink agreement: paid from your balance / card
    for (Card card : shipink.cards().all()) {
        if (Boolean.TRUE.equals(card.isDefault())) {
            request.setCardId(card.getId());
        }
    }
}
Shipment shipment = shipink.shipments().create(request);
System.out.println("label: " + shipment.getDocument().getLabels().get(0).getPdf());

// 5. Tracking
Tracking tracking = shipink.trackings().get(shipment.getTracking().getId());
System.out.println(tracking.getStatus().getCode()); // pending, in-transit, delivered ...
```

The client is in `io.shipink`, the request and answer types in `io.shipink.model`.

Create **one** `Shipink` and share it (it is thread-safe): that reuses the token and the connections. The calls block; on Java 21+ they run well on virtual threads.

## What is covered

| Method | Calls |
|---|---|
| `orders()` | `list`, `all`, `get`, `create`, `update`, `delete` |
| `shipments()` | `list`, `all`, `get`, `create`, `delete` (cancel) |
| `rates()` | `calculate` |
| `trackings()` | `get` |
| `addresses()` | `list`, `all`, `get`, `create`, `update`, `delete` |
| `warehouses()` | `list`, `all`, `get`, `create`, `update`, `delete` |
| `carriers()`, `carrierServices()` | `list` |
| `carrierAccounts()`, `cards()` | `list`, `all` |

## Lists

`list(page, limit)` returns one `Page` (`getItems()`, `getTotal()`, `hasMore()`); pages start at 1 and `limit` is at most 100. `list()` is the first 10. `all()` fetches the pages as you iterate:

```java
for (Order order : shipink.orders().all()) {
    ...
}
```

## Errors

Everything the SDK throws is a `ShipinkException` (unchecked):

| Exception | When |
|---|---|
| `ShipinkApiException` | The API answered with an error |
| `ShipinkAuthException` | Wrong username or password (a `ShipinkApiException`) |
| `ShipinkTimeoutException` | The time limit ran out |
| `ShipinkConnectionException` | The API could not be reached, or the connection broke |

```java
try {
    shipink.shipments().create(request);
} catch (ShipinkApiException e) {
    if (ErrorCode.INVALID_INPUT.equals(e.getCode())) {
        for (ErrorDetail detail : e.getDetails()) {
            System.out.println(detail.getField() + ": " + detail.getError());
        }
        System.out.println(e.getCarrierError()); // the carrier's own message, when there is one
    } else {
        throw e;
    }
}
```

Branch on `getCode()` (`ErrorCode`), not on the message: the message is localized. `getStatus()` is the HTTP status and `getBody()` the start of the raw answer.

## Creating shipments safely

`shipments().create` waits for the carrier (up to 45 seconds) and is **not idempotent**.

- The SDK repeats it only when the API answers `CARRIER_UNAVAILABLE` or `SHIPMENT_CARRIER_REQUEST_TIMEOUT`. In those cases no shipment was created and any charge was reverted.
- If it ends in a `ShipinkTimeoutException` or a `ShipinkConnectionException`, the shipment **may exist**. Look for your order in `shipments().list()` before you send it again, or you may buy a second label.
- Cash on delivery: `.setPayment(new ShipmentPayment().setType(PaymentType.COD_CASH).setAmount(599.80).setCurrency("TRY"))`. Pass `.setPaymentType(List.of(PaymentType.COD_CASH))` to `rates().calculate` to list only the services that support it.
- Returns: `.setDirection(Direction.INCOMING)`.

## Good to know

- Prices exclude VAT. On Shipink agreements `getCarrierService().getCharge()` (or `getChargeTry()`) is what is debited from your balance.
- A rate price of `0` means "no price for this route", not free. Check `rate.hasPrice()`.
- `getDeliveryTime()` is in hours.
- A label link returns 404 until `label.isReady()`.
- Getters return `null` for a field the answer did not carry, and a setter left uncalled sends nothing. Numbers and booleans are therefore `Double`, `Integer` and `Boolean`.
- Dates are `java.time.Instant`.

## Options

```java
Shipink shipink = Shipink.builder(username, password)
        .environment(Environment.TEST)
        .timeout(Duration.ofSeconds(20))
        .build();
```

| Method | Default | |
|---|---|---|
| `environment` | `PRODUCTION` | `TEST` is `https://api.dev.shipink.io` |
| `baseUrl` | – | Overrides the environment |
| `timeout` | 30 s | The time limit of one request |
| `shipmentTimeout` | 60 s | The same for `shipments().create`; keep it above 45 s |
| `maxRetries` | 2 | Reads on network / gateway errors, and anything the API marks retryable. `0` turns it off |
| `httpClient` | own client | Your `java.net.http.HttpClient` (proxy, executor, TLS) |

## Development

```
mvn test
```

The tests run against a local HTTP server that plays Shipink. They make no calls to Shipink.

## License

[MIT](LICENSE)
