class Solution {
    public int func(List<String> x){
        int mx=0;
        for(String s:x){
            HashMap<Character,Integer> m=new HashMap<>();
            boolean flag=true;
            for(int i=0;i<s.length();i++){
                m.put(s.charAt(i),m.getOrDefault(s.charAt(i),0)+1);
                if(m.get(s.charAt(i))>2){
                    flag=false;
                    break;
                }
            }
                if(flag){
                    mx=Math.max(mx,s.length());
                }
        }
        return mx;
    }
    public int maximumLengthSubstring(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        int n=s.length();
      /*  int mx=0,l=0;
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
        return mx;*/
        List<String> x=new ArrayList<>();
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                String str=s.substring(i,j+1);
                x.add(str);
            }
        }
        return func(x);
     }
}