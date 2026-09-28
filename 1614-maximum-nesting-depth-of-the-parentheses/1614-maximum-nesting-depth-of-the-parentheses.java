class Solution {
    public int maxDepth(String s) {
        int oc=0;
        int fc=0,n=s.length();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(c=='('){
                st.push(c);
                oc++;
                fc=Math.max(oc,fc);
            }
            else if(c==')'){
                if(!st.isEmpty() && st.peek()=='('){
                    st.pop();
                    oc--;
                }
            }
        }
        return fc;
        }
}