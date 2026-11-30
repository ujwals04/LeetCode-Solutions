class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        Set<Integer>ans=new LinkedHashSet<>();
        for(int i:arr){
            ans.add(i);
        }
        return new ArrayList<>(ans);
    }
}
