class Solution {
    public class Pair{
        char ch;
        int fr;
        public Pair(char c,int f){
            ch=c;
            fr=f;
        }
    }
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->a.fr-b.fr);
        for(Character i:mp.keySet()){
            Pair p=new Pair(i,mp.get(i));
            pq.add(p);
        }
        int del=0;
        while(mp.size()>k){
            Pair p=pq.remove();
            del+=p.fr;
            mp.remove(p.ch);
        }
        return del;
    }
}