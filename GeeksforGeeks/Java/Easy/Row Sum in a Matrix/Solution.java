class Solution {
    public static int[] rowSum(int mat[][]) {
        // Code here
        int r=mat.length;
        int c=mat[0].length;
        int ans[]=new int[r];
        int k=0;
        for(int i=0;i<r;i++){
            int sum=0;
            for(int j=0;j<c;j++){
                sum+=mat[i][j];
            }
            ans[k]=sum;
            k++;
        }
        return ans;
    }
}