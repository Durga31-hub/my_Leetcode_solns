class Solution {
    public boolean canAliceWin(int n) {
        boolean alice=false;
        int t=10;
        while(n>=t){
            alice=!alice;
            n=n-t;
            t--;
        }
        if(alice)return true;
        else return false;
    }
}