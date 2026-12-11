class Solution {
    public int lastStoneWeight(int[] s) {
        int n=s.length;
        if(n==1)return s[0];
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->(b-a));
        for(int i=0;i<s.length;i++){
            pq.add(s[i]);
        }
        while(pq.size()>1){
            int x=pq.remove();
            int y=pq.remove();
            if(y<x)pq.add(x-y);
        }
        if(pq.size()==0)return 0;
        return pq.remove();
    }
}