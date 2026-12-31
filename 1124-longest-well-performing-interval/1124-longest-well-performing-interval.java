class Solution {
    public int longestWPI(int[] h) {
        int n=h.length;
        HashMap<Integer,Integer> mp=new HashMap<>();
        int ps[]=new int[n];
        ps[0]=h[0]>8?1:-1;
        for(int i=1;i<n;i++){
            if(h[i]>8){
                ps[i]=ps[i-1]+1;
            }
            else ps[i]=ps[i-1]-1;
        }
        int mx=0;
        for(int i=0;i<n;i++){
             if(ps[i]>0){
                mx=Math.max(mx,i+1);
             }
             if(mp.containsKey(ps[i]-1)){
                mx=Math.max(mx,i-mp.get(ps[i]-1));
             }
             if(!mp.containsKey(ps[i]))mp.put(ps[i],i);
        }
        return mx;
    }
}
