class Solution {
    public String[] findWords(String[] words) {
        String a="qwertyuiop";
        String b="asdfghjkl";
        String c="zxcvbnm";
        List<String> ans=new ArrayList<>();
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<a.length();i++){
            mp.put(a.charAt(i),1);
        }
        for(int i=0;i<b.length();i++){
            mp.put(b.charAt(i),2);
        }
        for(int i=0;i<c.length();i++){
            mp.put(c.charAt(i),3);
        }
        for(String i:words){
            String o=i.toLowerCase();
            int row=mp.get(o.charAt(0));
            boolean fl=true;
            for(int k=1;k<o.length();k++){
                if(mp.get(o.charAt(k))!=row){
                    fl=false;
                    break;
                }
            }
                if(fl)ans.add(i);
        }
        String[] x=new String[ans.size()];
        int j=0;
        for(String i:ans){
            x[j]=i;
            j++;
        }
        return x;
    }
}