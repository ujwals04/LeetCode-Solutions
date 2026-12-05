class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int maxProfit=0;
        int j=1,i=0;
        while(j<prices.length){
           profit=prices[j]-prices[i];
           maxProfit=Math.max(profit,maxProfit);
           if(profit<0){
            i=j;
            j++;
           }else{
            j++;
           }

        }
        return maxProfit;
    }
}