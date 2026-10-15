class Solution {
    static boolean check(int st,int n,String a,List<String> w,int dp[]){
        if(st>=n)return true;
        if(dp[st]!=-1)return dp[st]==1;
        for(int i=st;i<a.length();i++){
            String t=a.substring(st,i+1);
            boolean pre=false;
            if(w.contains(t)){
                dp[st]=1;
                pre=true;
            }
            dp[st]=0;
            if(pre){
                if(check(i+1,n,a,w,dp))return true;
            }
        }
        return false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean sp;
        int n=s.length();
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        sp=check(0,s.length(),s,wordDict,dp);
        return sp;
    }
}
