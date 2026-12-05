class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int maxProfit=Integer.MIN_VALUE;
        for(int i=0;i<prices.length;i++){
           for(int j=i+1;j<prices.length;j++){
            profit=prices[j]-prices[i];
            if(profit<0){
                break;
            }
            maxProfit=Math.max(profit,maxProfit);
           }
        }
        if(maxProfit<0){
            maxProfit=0;
        }
        return maxProfit;
    }
}