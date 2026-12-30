package dev.breno.labs.week08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipmentTest {

    @Test
    void dispatcherCanOnlyBeCalledOneTime(){
        Shipment shipment = new Shipment(ShippingType.EXPRESS, 10);

        shipment.dispatch();

        assertThrows(IllegalStateException.class, shipment::dispatch);
    }

    @Test
    void expressTypeHas10KgLimit(){
        assertThrows(IllegalArgumentException.class, () -> new Shipment(ShippingType.EXPRESS, 11));

    }

    @Test
    void pickupTypeHas50KgLimit(){
        assertThrows(IllegalArgumentException.class, () -> new Shipment(ShippingType.PICKUP, 51));

    }

    @Test
    void standardTypeHas30KgLimit(){
        assertThrows(IllegalArgumentException.class, () -> new Shipment(ShippingType.STANDARD, 31));

    }

}