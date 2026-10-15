class Solution {
    public boolean func(int mid,int p[],int h){
        int ts=0;
        for(int i=0;i<p.length;i++){
            ts+=Math.ceil((double)p[i]/mid);
        }
        if(ts<=h)return true;
        return false;
    }
    public int minEatingSpeed(int[] pi, int h) {
        Arrays.sort(pi);
        int l=1,r=pi[pi.length-1],ans=0;
        while(l<=r){
            int m=l+(r-l)/2;
            if(func(m,pi,h)){
                ans=m;
                r=m-1;
            }
            else
            l=m+1;
        }
        return ans;
    }
}