package dev.breno.leetcode.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BestTimeToBuyAndSellStockTest {

    BestTimeToBuyAndSellStock stock = new BestTimeToBuyAndSellStock();

    @Test
    void normalCaseProfit() {
        int[] prices = new int[]{7,1,5,3,6,4};


        assertEquals(5, stock.maxProfit(prices));
    }

    @Test
    void priceOnlyGoesDown() {
        int[] prices = new int[]{7,6,4,3,1};


        assertEquals(0, stock.maxProfit(prices));
    }

    @Test
    void test3() {
        int[] prices = new int[]{3, 8, 1, 4};


        assertEquals(5, stock.maxProfit(prices));
    }

}