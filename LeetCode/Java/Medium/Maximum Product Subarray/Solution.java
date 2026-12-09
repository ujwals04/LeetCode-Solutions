class Solution {
    public int maxProduct(int[] nums) {
        int prod = nums[0];
        int maxProd=prod;
        for(int i=;i<nums.length;i++){
            prod*=nums[i];
            maxProd=Math.max(maxProd,prod);
            if(prod<0){
                prod=1;
            }
        }
        return maxProd;
    }
}