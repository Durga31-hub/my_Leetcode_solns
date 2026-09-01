class Solution {
    public int passThePillow(int n, int t) {
        int i=1,en=n-1;
        boolean fl=true;
        for(int c=0;c<t;c++){
            if(c!=0 && c%en==0){
                fl=!fl;
            }
            if(fl)i++;
            else i--;
        }
        return i;
    }
}