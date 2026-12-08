package io.shipink;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Objects;
import java.util.function.LongSupplier;

/**
 * The Shipink API client. Create one and share it: it is thread-safe, and sharing it reuses the token
 * and the connections.
 *
 * <pre>{@code
 * Shipink shipink = Shipink.builder(username, password).environment(Environment.TEST).build();
 * Order order = shipink.orders().get("fF3jGNEosBXM");
 * }</pre>
 *
 * It signs in on the first call, keeps the token and renews it before it expires.
 */
public final class Shipink {
    private final Orders orders;
    private final Shipments shipments;
    private final Rates rates;
    private final Trackings trackings;
    private final Addresses addresses;
    private final Warehouses warehouses;
    private final Carriers carriers;
    private final CarrierServices carrierServices;
    private final CarrierAccounts carrierAccounts;
    private final Cards cards;

    private Shipink(Transport transport) {
        orders = new Orders(transport);
        shipments = new Shipments(transport);
        rates = new Rates(transport);
        trackings = new Trackings(transport);
        addresses = new Addresses(transport);
        warehouses = new Warehouses(transport);
        carriers = new Carriers(transport);
        carrierServices = new CarrierServices(transport);
        carrierAccounts = new CarrierAccounts(transport);
        cards = new Cards(transport);
    }

    /** A client for the production environment with the default settings. */
    public static Shipink create(String username, String password) {
        return builder(username, password).build();
    }

    /** Starts a client; the username and password are the ones you sign in to Shipink with. */
    public static Builder builder(String username, String password) {
        return new Builder(username, password);
    }

    /** Orders. An order must exist before a shipment can be created for it. */
    public Orders orders() {
        return orders;
    }

    /** Shipments and their labels. */
    public Shipments shipments() {
        return shipments;
    }

    /** Shipping prices. */
    public Rates rates() {
        return rates;
    }

    /** Delivery status. */
    public Trackings trackings() {
        return trackings;
    }

    /** The address book: saved customer and recipient addresses. */
    public Addresses addresses() {
        return addresses;
    }

    /** Warehouses: the addresses you ship from. */
    public Warehouses warehouses() {
        return warehouses;
    }

    /** The carriers available in Shipink. */
    public Carriers carriers() {
        return carriers;
    }

    /** The services the carriers offer. */
    public CarrierServices carrierServices() {
        return carrierServices;
    }

    /** The carrier accounts linked to your Shipink account. */
    public CarrierAccounts carrierAccounts() {
        return carrierAccounts;
    }

    /** Payment cards. A card id is needed to create shipments on Shipink agreements. */
    public Cards cards() {
        return cards;
    }

    public static final class Builder {
        private final String username;
        private final String password;
        private String baseUrl = Environment.PRODUCTION.getBaseUrl();
        private Duration timeout = Duration.ofSeconds(30);
        private Duration shipmentTimeout = Duration.ofSeconds(60);
        private int maxRetries = 2;
        private HttpClient httpClient;
        private LongSupplier clock = System::currentTimeMillis;
        private Transport.Sleeper sleeper = Thread::sleep;

        private Builder(String username, String password) {
            if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
                throw new IllegalArgumentException("Shipink: username and password are required.");
            }
            this.username = username;
            this.password = password;
        }

        /** Production when not set. */
        public Builder environment(Environment environment) {
            this.baseUrl = Objects.requireNonNull(environment, "environment").getBaseUrl();
            return this;
        }

        /** Overrides the environment, e.g. for a proxy. */
        public Builder baseUrl(String baseUrl) {
            Objects.requireNonNull(baseUrl, "baseUrl");
            this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
            return this;
        }

        /** The time limit of one request. 30 seconds when not set. */
        public Builder timeout(Duration timeout) {
            this.timeout = positive(timeout);
            return this;
        }

        /** The time limit of creating a shipment, which waits for the carrier. 60 seconds; keep it above 45. */
        public Builder shipmentTimeout(Duration shipmentTimeout) {
            this.shipmentTimeout = positive(shipmentTimeout);
            return this;
        }

        /**
         * How many times a request is repeated: reads on network and gateway errors, and anything the API
         * marks retryable. 2 when not set; 0 turns it off.
         */
        public Builder maxRetries(int maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("Shipink: maxRetries cannot be negative.");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /** Your own HttpClient (proxy, executor, TLS settings). */
        public Builder httpClient(HttpClient httpClient) {
            this.httpClient = Objects.requireNonNull(httpClient, "httpClient");
            return this;
        }

        Builder clock(LongSupplier clock) {
            this.clock = clock;
            return this;
        }

        Builder sleeper(Transport.Sleeper sleeper) {
            this.sleeper = sleeper;
            return this;
        }

        public Shipink build() {
            HttpClient http = httpClient != null
                    ? httpClient
                    : HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
            return new Shipink(new Transport(
                    baseUrl, username, password, timeout, shipmentTimeout, maxRetries, http, clock, sleeper));
        }

        private static Duration positive(Duration value) {
            if (value == null || value.isZero() || value.isNegative()) {
                throw new IllegalArgumentException("Shipink: timeouts must be positive.");
            }
            return value;
        }
    }
}
