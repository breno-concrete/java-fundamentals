package dev.breno.leetcode.arrayshashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductOfArrayExceptSelfTest {


    ProductOfArrayExceptSelf product = new ProductOfArrayExceptSelf();

    @Test
    void test1(){
        int[] nums = {1,2,3,4};
        assertArrayEquals(new int[]{24,12,8,6}, product.productExceptSelf(nums));
    }

    @Test
    void test2(){
        int[] nums = {-1, 1, 0, -3, 3};
        assertArrayEquals(new int[]{0,0,9,0,0}, product.productExceptSelf(nums));
    }

}