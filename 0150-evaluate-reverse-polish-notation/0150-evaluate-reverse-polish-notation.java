class Solution {
    public int evalRPN(String[] tok) {
        Stack<Integer> st=new Stack<>();
        int n=tok.length;
        String op="+-*/";
        for(int i=0;i<n;i++){
            if(op.contains(tok[i])){
                int x=st.pop();
                int y=st.pop();
                if(tok[i].equals("+"))st.push(x+y);
                else if(tok[i].equals("-"))st.push(y-x);
                else if(tok[i].equals("*"))st.push(x*y);
                else{
                    st.push(y/x);
                }
            }
            else{
            int a=Integer.parseInt(tok[i]);
            st.push(a);
            }
        }
        return st.peek();
    }
}