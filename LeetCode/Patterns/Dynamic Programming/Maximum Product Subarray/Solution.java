class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=0;
        int prod = ;
        for(int num:nums){
            prod*=num;
            maxProd=Math.max(maxProd,prod);
            if(prod<0){
                prod=1;
            }
        }
        return maxProd;
    }
}