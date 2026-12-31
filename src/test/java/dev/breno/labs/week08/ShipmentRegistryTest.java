package dev.breno.labs.week08;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ShipmentRegistryTest {

    ShipmentRegistry shipmentRegistry = new ShipmentRegistry();
    Shipment shipment = new Shipment(ShippingType.EXPRESS, 5);

    @Test
    void existingShipmentItIsretuned(){
        shipmentRegistry.register("BR001", shipment);
        assertEquals(shipment, shipmentRegistry.getByCode("BR001"));

    }

    @Test
    void nonExistingShipmentThrowsException(){

        Map<String, Shipment> map = new HashMap<>();



        assertThrows(ShipmentNotFoundException.class, () -> shipmentRegistry.getByCode("BR001"));

    }

    @Test
    void findByCodeReturnEmptyWhenNotFind(){
        assertTrue(shipmentRegistry.findByCode("BR001").isEmpty());
    }

}