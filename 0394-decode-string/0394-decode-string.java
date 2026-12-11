class Solution {
    public String decodeString(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch!=']')st.push(ch);
            else{
                StringBuilder tar=new StringBuilder();
                while(st.peek()!='['){
                    tar.append(st.pop());
                }
                st.pop();
                tar.reverse();
                StringBuilder ans=new StringBuilder();
                int k=st.pop()-'0';
                for(int j=0;j<k;j++){
                    ans.append(tar);
                }
                for(int j=0;j<ans.length();j++)st.push(ans.charAt(j));
            }
        }
        for(char i:st)sb.append(i);
        return sb.toString();
    }
}