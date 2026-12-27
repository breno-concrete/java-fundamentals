package dev.breno.labs.week08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShippingTypeTest {


    @Test
    void negativeWeightIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ShippingType.STANDARD.costInCents(-2));
    }

    @Test
    void basePricePlusPricePerKg() {
        assertEquals(1300, ShippingType.STANDARD.costInCents(3));
        assertEquals(7, ShippingType.STANDARD.deliveryDays());
    }

    @Test
    void pickupIsFreeAndTakesOneDay() {
        assertEquals(0, ShippingType.PICKUP.costInCents(3));
        assertEquals(1, ShippingType.PICKUP.deliveryDays());
    }

}