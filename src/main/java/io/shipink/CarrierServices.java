package io.shipink;

import io.shipink.model.CarrierService;
import java.util.List;

/** The services the carriers offer. */
public final class CarrierServices {
    private final Transport transport;

    CarrierServices(Transport transport) {
        this.transport = transport;
    }

    /** The services of all carriers. */
    public List<CarrierService> list() {
        return list(null);
    }

    /** The services of one carrier (e.g. "sendeo"), or of all carriers when carrierId is null. */
    public List<CarrierService> list(String carrierId) {
        String path = "/carrier-services";
        if (carrierId != null && !carrierId.isEmpty()) {
            path += "?carrier_id=" + Transport.encode(carrierId);
        }
        return transport.list("GET", path, null, CarrierService.class);
    }
}
