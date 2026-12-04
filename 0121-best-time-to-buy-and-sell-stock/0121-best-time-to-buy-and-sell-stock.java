class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int sell = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < min) {
                min = prices[i];
            } else {
                sell = Math.max(sell, prices[i] - min);
            }
        }

        return sell;
    }
}