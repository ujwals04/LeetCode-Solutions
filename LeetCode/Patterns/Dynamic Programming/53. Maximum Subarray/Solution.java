class Solution {
    public int maxSubArray(int[] nums) {
        int currMax=nums[0];
        int maxSum=nums[0];
        for(int i=1;i<nums.length;i++){
            // sum+=nums[i];
            // maxSum=Math.max(sum,maxSum);
            // if(sum<0){
            //     sum=0;
            // }
            currMax = Math.max(nums[i], currMax + nums[i]);
            maxSum = Math.max(maxSum, currMax);
        }
        return maxSum;
    }
}