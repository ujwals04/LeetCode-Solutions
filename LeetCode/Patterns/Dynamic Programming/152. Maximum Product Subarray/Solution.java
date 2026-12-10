class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=nums[0];
        int minProd=nums[0];
        int prod = nums[0];
        

        for(int i=1;i<nums.length;i++){

            if(nums[i]<0){
                // int t=maxProd;
                // maxProd=minProd;
                // minProd=t;
                int max=maxProd;
                int min=minProd;
                maxProd=Math.max(nums[i],nums[i]*min);
                minProd=Math.min(nums[i],nums[i]*max);
            }else{

            maxProd=Math.max(nums[i],nums[i]*maxProd);
            minProd=Math.min(nums[i],nums[i]*minProd);
            }
            prod=Math.max(maxProd,prod);

        }
        return prod;
    }
}