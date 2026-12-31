class Solution {
    public int findCenter(int[][] edges) {
        int n=0;
        for(int i[]:edges){
            int node=Math.max(i[0],i[1]);
            n=Math.max(n,node);
        }
        int[] nod=new int[n+1];
        for(int i[]:edges){
            int a=i[0];
            int b=i[1];
            nod[b]++;
            nod[a]++;
        }
        int ce=0;
        for(int i=1;i<=n;i++){
            if(nod[i]==n-1)return i;
        }
        return ce;
    }
}