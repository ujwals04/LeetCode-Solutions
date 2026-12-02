class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        int target=0;
        Set<List<Integer>>result = new HashSet<>();
        for(int i=0;i<n;i++){
            
            Map<Integer,Integer>map=new HashMap<>();
            
            for(int j=i+1;j<n;j++){
                ArrayList<Integer>list=new ArrayList<>();
                int comp=target-nums[i]-nums[j];
                if(map.containsKey(comp)){
                    list.add(nums[i]);
                    list.add(comp);
                    list.add(nums[j]);
                    
                    Collections.sort(list);
                    result.add(list);
                }
                map.put(nums[j],j);   
            }   
        }
        return new ArrayList<>(result);
    }
}