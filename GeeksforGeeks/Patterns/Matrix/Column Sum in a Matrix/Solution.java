class Solution {
    public static int[] colSum(int mat[][]) {
        // Code Here
        int r=mat.length;
        int c=mat[0].length;
        int ans[]=new int[c];
        int k=0;
        for(int i=0;i<c;i++){
            int val=0;
            for(int j=0;j<r;j++){
                val+=mat[j][i];
            }
            ans[k]=val;
            k++;
        }
        return ans;
    }
}