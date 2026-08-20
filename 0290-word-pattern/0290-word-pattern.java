class Solution {
    public boolean wordPattern(String pa, String s) {
        HashMap<Character,String> mp=new HashMap<>();
        HashMap<String,Character> se=new HashMap<>();
        int n=pa.length();
        char arr[]=pa.toCharArray();
        String b[]=s.split(" ");
        if(n!=b.length)return false;
        for(int i=0;i<n;i++){
            if(!mp.containsKey(arr[i]))mp.put(arr[i],b[i]);
            if(!se.containsKey(b[i]))se.put(b[i],arr[i]);
        }
        for(int i=0;i<n;i++){
            String tar=mp.get(arr[i]);
            Character t=se.get(b[i]);
            if(!tar.equals(b[i]))return false;
            if(!t.equals(arr[i]))return false;
        }
        return true;       
    }
}