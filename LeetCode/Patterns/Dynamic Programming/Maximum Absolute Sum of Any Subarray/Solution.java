class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currMax=0;
        int maxSum=0;

        int currMin=0;
        int minSum=0;

        for(int i=1;i<nums.length;i++){
            currMax+=nums[i];

            currMax=Math.max(0,currMax);
            maxSum=Math.max(currMax,maxSum);

            currMin+=nums[i];
            currMin=Math.min(0,currMin);
            minSum=Math.min(minSum,currMin);
        }
        return Math.max(maxSum,Math.abs(minSum));
    }
}