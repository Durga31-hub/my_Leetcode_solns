class Solution {
    public static int mx;
      public void func(int c,int h[],Stack<Integer> st){
       int ps[]=new int[c];
       int ns[]=new int[c];
       ps[0]=-1;
       st.push(0);
       for(int i=1;i<c;i++){
           while(!st.isEmpty() && h[st.peek()]>=h[i])st.pop();
           if(st.isEmpty())ps[i]=-1;
           else ps[i]=st.peek();
           st.push(i);
       }
       st.clear();
       
       //next smaller
       ns[c-1]=c;
       st.push(c-1);
       for(int i=c-2;i>=0;i--){
           while(!st.isEmpty() && h[st.peek()]>=h[i])st.pop();
           if(st.isEmpty())ns[i]=c;
           else ns[i]=st.peek();
           st.push(i);
       }
       int area=0;
       for(int i=0;i<c;i++){
           int wi=ns[i]-ps[i]-1;
           int ans=wi*h[i];
           area=Math.max(area,ans);
       }
       mx=Math.max(mx,area);
    }
    public int maximalRectangle(char[][] matrix) {
        // code here
        int r=matrix.length;
        int c=matrix[0].length;
        int[][] mat=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                mat[i][j]=matrix[i][j]-'0';
            }
        }
        int ps[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                ps[i][j]=mat[i][j];
            }
        }
        for(int j=0;j<c;j++){
            for(int i=1;i<r;i++){
                if(mat[i][j]!=0)ps[i][j]=ps[i-1][j]+mat[i][j];
                else ps[i][j]=0;
            }
        }
        mx=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<r;i++){
            func(c,ps[i],st);
            st.clear();
        }
        return mx;
    }
}