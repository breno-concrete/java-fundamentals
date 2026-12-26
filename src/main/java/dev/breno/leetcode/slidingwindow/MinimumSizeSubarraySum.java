package dev.breno.leetcode.slidingwindow;

//https://leetcode.com/problems/minimum-size-subarray-sum/description/
public class MinimumSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {
        int best = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;
        for (int right = 0; right <nums.length; right++) {
            sum += nums[right];

            while (sum >= target){
                best = Math.min(best, right - left + 1);
                sum -= nums[left];
                left++;
            }

        }

        return best == Integer.MAX_VALUE ? 0 : best;
    }



}
