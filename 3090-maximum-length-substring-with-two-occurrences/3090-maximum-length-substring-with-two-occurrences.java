class Solution {
    public int maximumLengthSubstring(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        int n=s.length();
        int mx=0,l=0;
        for(int i=0;i<n;i++){
            char d=s.charAt(i);
            mp.put(d,mp.getOrDefault(d,0)+1);
            while(mp.get(d)>2 && l<i){
                int f=mp.get(s.charAt(l));
                mp.put(s.charAt(l),f-1);
                if(f<=0)mp.remove(s.charAt(l));
                l++;
            }
            mx=Math.max(mx,i-l+1);
        }
        return mx;
     }
}