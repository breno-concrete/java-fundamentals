package dev.breno.labs.week07;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    @Test
    void negativePriceThrows() {
        assertThrows(IllegalArgumentException.class,  () -> new Item("Copo", -2));
    }

}