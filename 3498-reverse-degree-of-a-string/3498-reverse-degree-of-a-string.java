class Solution {
    public int reverseDegree(String s) {
        int ts=0;
        HashMap<Character,Integer> mp=new HashMap<>();
        int val=26;
        for(char a='a';a<='z';a++){
            mp.put(a,val);
            val--;
        }
        for(int i=0;i<s.length();i++){
            ts+=mp.get(s.charAt(i))*(i+1);
        }
        return ts;
    }
}