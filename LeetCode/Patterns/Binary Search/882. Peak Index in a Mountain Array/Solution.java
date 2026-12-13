class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n= arr.length;
        int start=0;
        int end=n-1;
        int peak=0;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                // peak=mid;
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]>arr[peak]){
                peak=i;
            }
        }

        return peak;
    }
}