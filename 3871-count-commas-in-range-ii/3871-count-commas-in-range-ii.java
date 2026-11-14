class Solution {
    public long countCommas(long n) {
        long s=1000;
        long a=0;
        long c=1;
        while(s<=n){
            long e=Math.min(n,s*1000-1);
            a=a+(e-s+1)*c;
            c++;
            s=s*1000;
        }
        return a;
    }
}