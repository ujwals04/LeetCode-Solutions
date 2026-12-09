class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=Integer.MIN_VALUE;
        int prod = 1;
        for(int num:nums){
            prod*=num;
            maxProd=Math.max(maxProd,prod);
            
        }
        return maxProd;
    }
}