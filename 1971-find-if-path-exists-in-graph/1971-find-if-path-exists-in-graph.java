class Solution {
    public boolean dfs(int ver,int n,HashMap<Integer,List<Integer>> mp,int d,boolean vis[]){
        if(ver==d)return true;
        vis[ver]=true;
        for(Integer i:mp.get(ver)){
            if(!vis[i]){
                boolean ans=dfs(i,n,mp,d,vis);
                if(ans==true)return true;
        }
        }
        return false;
    }
    public boolean validPath(int n, int[][] ed, int s, int d) {
        HashMap<Integer,List<Integer>> mp=new HashMap<>();
        int l=ed.length;
        if(s==d)return true;
        for(int i=0;i<n;i++)mp.put(i,new ArrayList<>());
        for(int i=0;i<l;i++){
            int a=ed[i][0];
            int b=ed[i][1];
            mp.get(a).add(b);
            mp.get(b).add(a);
        }
        boolean vis[]=new boolean[n];
        List<Integer> x=mp.get(s);
        if(x.contains(d))return true;
        return dfs(s,n,mp,d,vis);
    }
}
