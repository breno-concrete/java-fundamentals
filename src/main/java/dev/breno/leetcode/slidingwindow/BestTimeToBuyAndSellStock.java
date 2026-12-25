package dev.breno.leetcode.slidingwindow;
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int bestProfit = 0;
        int left = 0;

        for (int right = 0; right < prices.length; right++){


            while (prices[left] > prices[right]) {
                left++;
            }
            bestProfit = Math.max(bestProfit, prices[right] - prices[left]);
        }
        return bestProfit;
    }

}
