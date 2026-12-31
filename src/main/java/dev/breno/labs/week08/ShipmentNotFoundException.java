package dev.breno.labs.week08;

public class ShipmentNotFoundException extends RuntimeException {
    public ShipmentNotFoundException(String code) {
        super("Shipment not found: " + code);
    }
}
