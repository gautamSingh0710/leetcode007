class Solution {
    public int maxProfit(int[] prices) {
     int max=0;
     int bestseller=prices[0];
     for(int i=1;i<prices.length;i++){
        if(prices[i]>bestseller){
            max=Math.max(max,prices[i]-bestseller);
        }
     
     bestseller=Math.min(bestseller,prices[i]);
     }
     return max;
    }
}