class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int k=p.length();
        int n=s.length();
        List<Integer> li=new ArrayList<>();
        if(k>n)return li;
        HashMap<Character,Integer> mp=new HashMap<>();
        HashMap<Character,Integer> np=new HashMap<>();
        for(int i=0;i<k;i++){
            np.put(p.charAt(i),np.getOrDefault(p.charAt(i),0)+1);
        }
        for(int i=0;i<k;i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        if(mp.equals(np))li.add(0);
        for(int i=k;i<n;i++){
              mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
              char ch=s.charAt(i-k);
              if(mp.get(ch)==1)mp.remove(ch);
              else mp.put(ch,mp.get(ch)-1);
              if(mp.equals(np)){
                 li.add(i-k+1);
              }
        }
        return li;
    }
}
