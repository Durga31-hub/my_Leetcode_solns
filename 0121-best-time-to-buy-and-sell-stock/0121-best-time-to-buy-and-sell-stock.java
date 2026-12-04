class Solution {
    public int maxProfit(int[] pr) {
        int prof=0;
        int n=pr.length;
        int max[]=new int[n];
        max[n-1]=pr[n-1];
        for(int i=n-2;i>=0;i--){
            max[i]=Math.max(pr[i],max[i+1]);
        }
        for(int i=0;i<n;i++){
            int ans=max[i]-pr[i];
            prof=Math.max(prof,ans);
        }
        return prof;
    }
}