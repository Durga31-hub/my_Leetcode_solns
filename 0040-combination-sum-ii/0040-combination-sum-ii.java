class Solution {
     void gen(int i,int s,int[] a,int n,int t,List<List<Integer>> c,List<Integer> y){
        if(s==t){
            c.add(new ArrayList<>(y));
            return;
        }
        if(s>t||i>=n)return;
        y.add(a[i]);
        gen(i+1,s+a[i],a,n,t,c,y);
        y.remove(y.size()-1);
        while(i<n-1 && a[i]==a[i+1]){
            i++;
        }
        gen(i+1,s,a,n,t,c,y);
    }
    public List<List<Integer>> combinationSum2(int[] ca, int target) {
        List<List<Integer>> li=new ArrayList<>();
        List<Integer> n=new ArrayList<>();
        Arrays.sort(ca);
        int len=ca.length;
        gen(0,0,ca,ca.length,target,li,n);
        return li;
    }
}
