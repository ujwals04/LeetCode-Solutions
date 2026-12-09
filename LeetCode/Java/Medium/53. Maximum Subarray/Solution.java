class Solution {
    public int maxSubArray(int[] nums) {
        int currMax=0;
        int maxSum=0;
        for(int i=0;i<nums.length;i++){
            // sum+=nums[i];
            // maxSum=Math.max(sum,maxSum);
            // if(sum<0){
            //     sum=0;
            // }
            currMax = Math.max(0, currMax + nums[i]);
            maxSum = Math.max(maxSum, currMax);
        }
        return maxSum;
    }
}