class Solution {
    public void setZeroes(int[][] mat) {
        int m=mat.length,n=mat[0].length;
        int[] rm=new int[m];
        int[] cm=new int[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
            if(mat[i][j]==0){
                rm[i]=1;
                cm[j]=1;
            }
        }
        }
        //mark rows,cols to modify as 1.
        for(int i=0;i<m;i++){
            if(rm[i]==1){
                for(int j=0;j<n;j++){
                    mat[i][j]=0;
                }
            }
        }
        for(int j=0;j<n;j++){
            if(cm[j]==1){
                for(int i=0;i<m;i++){
                    mat[i][j]=0;
                }
            }
        }
}
}
