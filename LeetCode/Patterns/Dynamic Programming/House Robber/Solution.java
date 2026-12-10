class Solution {
    public int rob(int[] nums) {
        int maxAmt1=0,maxAmt2=0;
        for(int i=0;i<nums.length;i++){
            if((i&1)==0){
                maxAmt1+=nums[i];
            }else{
                maxAmt2+=nums[i];
            }
        }
        return Math.max(maxAmt1,maxAmt2);
    }
}