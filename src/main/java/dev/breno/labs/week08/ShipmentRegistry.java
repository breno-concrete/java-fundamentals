package dev.breno.labs.week08;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ShipmentRegistry {

    private final Map<String, Shipment> codex;

    public ShipmentRegistry(){
        this.codex = new HashMap<>();
    }

    public void register(String trackingCode, Shipment shipment){
        codex.put(trackingCode, shipment);
    }

    public Optional<Shipment> findByCode(String trackingCode){
        return Optional.ofNullable(codex.get(trackingCode));
    }

    public Shipment getByCode(String trackingCode){
        return findByCode(trackingCode)
                .orElseThrow(() -> new ShipmentNotFoundException(trackingCode));
    }
}
