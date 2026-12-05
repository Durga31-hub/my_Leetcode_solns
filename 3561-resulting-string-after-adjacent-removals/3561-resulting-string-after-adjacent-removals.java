class Solution {
    public String resultingString(String s) {
        HashMap<Character,Integer>  mp=new HashMap<>();
        int n=s.length();
        int f=1;
        char c='a';
        for(int i=0;i<26;i++){
            mp.put(c,f);
            c++;
            f++;
        }
        Stack<Character> st=new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<n;i++){
            char ch=s.charAt(i);
            int a=mp.get(ch);
            boolean add=true;
            if(!st.isEmpty()){
                int b=mp.get(st.peek());
                if((ch=='a'&& st.peek()=='z'||ch=='z'&& st.peek()=='a')||(Math.abs(b-a)==1)){
                    st.pop();  
                }
                else st.push(ch);
            }
            else st.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(Character i:st)sb.append(i);
        return sb.toString();
    }
}
