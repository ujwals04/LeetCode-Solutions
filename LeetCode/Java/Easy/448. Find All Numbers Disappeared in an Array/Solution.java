class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer>ans= new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int a=Math.abs(nums[i]);
            if(nums[a-1]>0){
                nums[a-1]=-nums[a-1];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ans.add(i+1);
            }
        }
        return ans;
    }
}