class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int r = 1;
        int max = 0;
        int profit =0;
        while(r<prices.length){
            if(prices[l]<prices[r]){
                profit = prices[r] - prices[l];
                max= Math.max(profit,max);
            }
            else{
                l=r;
            }
            r++;
        }
        return max;
    }
}