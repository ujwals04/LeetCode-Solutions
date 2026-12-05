class Solution {
    public int maxProfit(int[] prices) {
        int b=0;
        int profit=0;
        int maxProfit=Integer.MIN_VALUE;
        for(int i=1;i<prices.length;i++){
            if(profit<0){
                b=i;
            }
            profit=prices[i]-prices[b];
            maxProfit=Math.max(maxProfit,profit);
        }
        return maxProfit;
    }
}