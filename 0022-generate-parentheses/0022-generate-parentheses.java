class Solution {
    public void gen(int i,int l,int ob,int cb,int n,String s,List<String> ans){
        if(i==l){
            ans.add(s);
            return;
        }
        if(ob<n){
            gen(i+1,l,ob+1,cb,n,s+"(",ans);
        }
        if(cb<ob){
            gen(i+1,l,ob,cb+1,n,s+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        gen(0,2*n,0,0,n,"",ans);
        return ans;
    }
}