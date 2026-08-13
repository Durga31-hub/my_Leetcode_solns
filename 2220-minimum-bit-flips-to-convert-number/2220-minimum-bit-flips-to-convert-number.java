class Solution {
    public int minBitFlips(int start, int goal) {
        int f=0;
        int ma=1;
        for(int i=0;i<32;i++){
            if(i!=0)ma=ma<<1;
            int a=ma&start;
            int b=ma&goal;
            if(a!=b)f++;
        }
        return f;
    }
}