class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int r=matrix.length;
        int c=matrix[0].length;

        List<Integer>ans = new ArrayList<>();

        int sR=0;
        int eR=r-1;
        int sC=0;
        int eC=c-1;

        while(sR<=eR && sC<=eC){
            //firstrow -> start col-end col
            for(int i=sC;i<=eC;i++){
                ans.add(matrix[sR][i]);
            }
            sR++;
            //lastcol -> start row- endrow
            for(int i=sR;i<=eR;i++){
                ans.add(matrix[i][eC]);
            }
            eC--;
            //lastrow -> end col- start col
            if(sR<=eR){
                for(int i=eC;i>=sC;i--){
                    ans.add(matrix[eR][i]);
                }
                eR--;
            }
            //firstcol-> endrow-startrow
            if(sC<=eC){
                for(int i=eR;i>=sR;i--){
                    ans.add(matrix[i][sC]);
                }
                sC++;
            }
        }
        return ans;
    }
}