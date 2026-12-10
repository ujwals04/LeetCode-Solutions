class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=nums[0];
        int prod = nums[0];
        int minProd=nums[0];

        for(int i=1;i<nums.length;i++){
            prod*=nums[i];
            maxProd=Math.max(maxProd,prod);
            minProd=Math.min(prod,minProd);

            if(prod==0 && i<nums.length){
                prod=nums[i];
            }
        }
        return maxProd;
    }
}