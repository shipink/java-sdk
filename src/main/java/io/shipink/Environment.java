package io.shipink;

/** The Shipink environments. */
public enum Environment {
    PRODUCTION("https://api.shipink.io"),
    /** For building and trying things out. Real cards do not work here. */
    TEST("https://api.dev.shipink.io");

    private final String baseUrl;

    Environment(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getBaseUrl() {
        return baseUrl;
    }
}
