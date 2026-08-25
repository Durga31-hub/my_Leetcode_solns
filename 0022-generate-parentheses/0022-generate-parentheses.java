class Solution {
    public void rec(int i,int len,int n,int ob,int cb,StringBuilder sb,List<String> li){
        if(i==len){
            if(ob==n && cb==n){
                li.add(sb.toString());
            }
            return;
        }
        if(ob<n){
            rec(i+1,len,n,ob+1,cb,sb.append("("),li);
            sb.deleteCharAt(sb.length()-1);
        }
        if(cb<ob){
            rec(i+1,len,n,ob,cb+1,sb.append(")"),li);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> li=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        int len=n*2;
        rec(0,len,n,0,0,sb,li);
        return li;
    }
}