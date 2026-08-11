class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st=new Stack<>();
        List<Integer> li=new ArrayList<>();
        for(int i=0;i<num.length();i++){
            int d=num.charAt(i)-'0';
            li.add(d);
        }
        int c=0;
        for(int i=0;i<num.length();i++){
            int curr=li.get(i);
            if(st.isEmpty()){
                st.push(curr);
            }
            else{
            while(!st.isEmpty() && c<k && st.peek()>curr){
                    st.pop();
                    c++;
            }
                st.push(curr);
            }
        }
        while(c<k && !st.isEmpty()){
            st.pop();
            c++;
        }
        StringBuilder sb=new StringBuilder();
        for(int i:st){
            sb.append(i);
        }
        String str=sb.toString();
        int sta=0;
        while(sta<str.length() && str.charAt(sta)=='0')sta++;
        String ans=str.substring(sta,sb.length());
        if(ans=="")return "0";
        return ans;
    }
}
