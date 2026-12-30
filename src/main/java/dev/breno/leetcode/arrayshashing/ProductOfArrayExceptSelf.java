package dev.breno.leetcode.arrayshashing;
// https://leetcode.com/problems/product-of-array-except-self/
public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];

        prefix[0] = 1;

        //left
        for(int i = 1; i < nums.length; i++) {
            prefix[i] = nums[i - 1] * prefix[i - 1];
        }

        //right
        int rightMult = 1;
        for(int i = nums.length - 2; i >= 0; i--) {
            rightMult = rightMult *  nums[i + 1];
            prefix[i] = rightMult * prefix[i];
        }


        return prefix;


    }
}
