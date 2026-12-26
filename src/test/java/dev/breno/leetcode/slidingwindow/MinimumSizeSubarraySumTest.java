package dev.breno.leetcode.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinimumSizeSubarraySumTest {

    MinimumSizeSubarraySum subarraySum = new MinimumSizeSubarraySum();

    @Test
    void returnsTwoWhenSubarrayHasOnlyTwoItem() {
        int[] array = new int[]{1, 2, 3};
        int target = 5;

        assertEquals(2, subarraySum.minSubArrayLen(target, array));
    }

    @Test
    void returnsOneWhenSubarrayHasOnlyOneItem() {
        int[] array = new int[]{1, 2, 3};
        int target = 1;

        assertEquals(1, subarraySum.minSubArrayLen(target, array));
    }

    @Test
    void returnsZeroWhenNoSubarrayReachesTarget() {
        int[] array = new int[]{1,1,1,1,1,1,1,1};
        int target = 11;

        assertEquals(0, subarraySum.minSubArrayLen(target, array));
    }

    @Test
    void returnsOneWhenOneItemIsBiggerThanTarget() {
        assertEquals(1, subarraySum.minSubArrayLen(4, new int[]{5}));
    }

}