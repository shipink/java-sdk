package io.shipink;

import io.shipink.model.Address;
import io.shipink.model.Card;
import io.shipink.model.Customer;
import io.shipink.model.Email;
import io.shipink.model.Order;
import io.shipink.model.OrderCreateRequest;
import io.shipink.model.OrderItem;
import io.shipink.model.Package;
import io.shipink.model.Phone;
import io.shipink.model.Rate;
import io.shipink.model.RateRecipient;
import io.shipink.model.RateRequest;
import io.shipink.model.Shipment;
import io.shipink.model.ShipmentCreateRequest;
import io.shipink.model.Tracking;
import io.shipink.model.Warehouse;
import java.util.Comparator;
import java.util.List;

/** The README quick start, kept here so that it is compiled. Needs a test account to run. */
final class QuickstartExample {
    public static void main(String[] args) {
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
    }

    private QuickstartExample() {}
}
