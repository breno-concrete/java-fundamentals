package dev.breno.labs.week07;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {


    @Test
    void totalCentsRecordValueOfTwoItems() {
        Item item1 = new Item("Faca", 30);
        Item item2 = new Item("Mesa", 300);

        Cart cart = new Cart();
        cart.add(item1);
        cart.add(item2);

        assertEquals(330,cart.totalInCents());
        assertEquals(List.of(item1, item2), cart.getItemList());
    }

    @Test
    void addItemIntoGetListDoesNotChangeTheOriginalList() {
        Cart cart = new Cart();
        cart.add(new Item("Faca", 5));

        List<Item> copyList = cart.getItemList();


        assertThrows(UnsupportedOperationException.class , () -> copyList.add(new Item("Bola", 40)));

    }

}