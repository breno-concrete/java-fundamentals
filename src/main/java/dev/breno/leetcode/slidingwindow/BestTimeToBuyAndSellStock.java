package dev.breno.leetcode.slidingwindow;
//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int best = 0;
        int minPrice = prices[0];

        for (int j = 1; j < prices.length; j++){
            if(minPrice <= prices[j]){
                best = Math.max(best, prices[j] - minPrice);
            } else {
                minPrice = prices[j];
            }

        }

        return best;
    }

}
