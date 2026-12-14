class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> mp=new HashMap<>();
        HashMap<Character,Integer> np=new HashMap<>();
        String ans=new String();
        int n=s.length();
        int m=t.length();
        int min=n+1;
        for(int i=0;i<m;i++)np.put(t.charAt(i),np.getOrDefault(t.charAt(i),0)+1);
        int l=0;
        int req=np.size();
        int form=0;
        for(int i=0;i<n;i++){
            char cu=s.charAt(i);
            mp.put(cu,mp.getOrDefault(cu,0)+1);
            if(np.containsKey(cu) && mp.get(cu).equals(np.get(cu)))form++;
            while(form==req){
                int len=i-l+1;
                if(len<min){
                   min=Math.min(min,len);
                   ans=s.substring(l,i+1);
                }
                char le=s.charAt(l);
                int fr=mp.get(le);
                if(np.containsKey(le) && fr-1<np.get(le)){
                    form--;
                }
                if(fr-1==0)mp.remove(le);
                else mp.put(le,fr-1);
                l++;
            }
        }
        return ans;
    }
}
