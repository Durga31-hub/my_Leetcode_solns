class Solution {
    public int largestRectangleArea(int[] h) {
        int n=h.length;
        int ps[]=new int[n];
        int ns[]=new int[n];
        ps[0]=-1;
        ns[n-1]=n;
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<n;i++){
             while(!st.isEmpty() && h[st.peek()]>=h[i]){
                st.pop();
             }
             ps[i]=-1;
             if(!st.isEmpty())ps[i]=st.peek();
             st.push(i);
        }
        st.clear();
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
             while(!st.isEmpty() && h[st.peek()]>=h[i]){
                st.pop();
             }
             ns[i]=n;
             if(!st.isEmpty())ns[i]=st.peek();
             st.push(i);
        }
        int mx=0;
        for(int i=0;i<n;i++){
            int e=ns[i]-ps[i]-1;
            int ans=e*h[i];
            mx=Math.max(mx,ans);
        }
        return mx;
    }
}
