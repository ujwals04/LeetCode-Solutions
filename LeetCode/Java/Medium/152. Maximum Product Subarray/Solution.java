class Solution {
    public int maxProduct(int[] nums) {
        int maxProd=nums[0];
        int prod = nums[0];
        int minProd=nums[0];
        int currMaxProd=nums[0];
        int currMinProd=nums[0];

        for(int i=1;i<nums.length;i++){
            prod*=nums[i];
            currMaxProd=Math.max(nums[i],prod);
            currMinProd=Math.min(prod,nums[i]);

            maxProd=Math.max(currMaxProd,maxProd);
            minProd=Math.min(currMinProd,minProd);

            maxProd=Math.max(maxProd,minProd);

            // if(prod==0 && i<nums.length){
            //     prod=nums[i];
            // }
        }
        return maxProd;
    }
}