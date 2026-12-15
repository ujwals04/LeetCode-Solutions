class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lowerBound=getLowerBound(nums,target);
        int upperBound=getUpperBound(nums,target);
        return new int[]{lowerBound,upperBound};
    }

    public static int getLowerBound(int nums[],int target){
        int n=nums.length;
        int start=0;
        int end=n-1;
        int lowerBound=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                lowerBound=mid;
            }
            if(nums[mid]>=target){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return lowerBound;
    }
    public static int getUpperBound(int nums[],int target){
        int n=nums.length;
        int start=0;
        int end=n-1;
        int upperBound=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                upperBound=mid;
            }
            if(nums[mid]<=target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return upperBound;
    }
}