class Solution {
    public int trap(int[] h) {
        int n=h.length;
        int s=0;
        int pr[]=new int[n];
        int nx[]=new int[n];
        pr[0]=h[0];
        nx[n-1]=h[n-1];
        for(int i=1;i<n;i++){
            pr[i]=Math.max(pr[i-1],h[i]);
        }
        for(int i=n-2;i>=0;i--){
            nx[i]=Math.max(nx[i+1],h[i]);
        }
        for(int i=0;i<n;i++){
            int w=Math.min(pr[i],nx[i]);
            s+=Math.abs(h[i]-w);
        }
        return s;
    }
}