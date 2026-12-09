class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=0;
        int prod = nums[0];
        for(int i=1;i<nums.length;i++){
            prod*=nums[i];
            maxProd=Math.max(maxProd,prod);
            if(prod<0){
                prod=1;
            }
        }
        return maxProd;
    }
}