class Solution {
    public int longestPalindrome(String s) {
        int n=s.length();
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            char d=s.charAt(i);
            mp.put(d,mp.getOrDefault(d,0)+1);
        }
        int len=0;
        for(Character i:mp.keySet()){
            int e=mp.get(i);
            if(e%2==0)len+=e;
            if(e%2==1){
                len+=(e-1);
            }
        }
        if(len<n)len++;
        return len;
    }
}