package dev.breno.leetcode.slidingwindow;
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int best = 0;
        int left = 0;

        for(int right = 0; right < prices.length; right++) {

            while (prices[left] > prices[right]){
                left++;
            }

            best = Math.max(best, prices[right] - prices[left]);

        }

        return best;
    }

}
