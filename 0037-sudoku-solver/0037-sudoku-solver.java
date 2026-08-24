class Solution {
    public boolean isvalid(char[][] bo,int i,int j,char c){
        //row check
        if(i>=9||j>=9)return false;
        for(int k=0;k<9;k++){
            if(bo[i][k]==c)return false;
        }
        //col 
        for(int k=0;k<9;k++){
            if(bo[k][j]==c)return false;
        }
        int rs=3*(i/3);
        int cs=3*(j/3);

        for(int m=rs;m<rs+3;m++){
            for(int n=cs;n<cs+3;n++){
                if(bo[m][n]==c)return false;
            }
        }
        return true;
    }
    public boolean solve(char[][] bo){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(bo[i][j]=='.'){
                    for(char c='1';c<='9';c++){
                       if(isvalid(bo,i,j,c)){
                          bo[i][j]=c;
                          if(solve(bo))return true;
                          bo[i][j]='.';
                       }
                    }
                 return false;
                }
            }
         }
         return true;
    }
    public void solveSudoku(char[][] bo) {
        solve(bo);
    }
}