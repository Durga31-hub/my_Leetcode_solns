class Solution {
    public void rec(int ind,int n,int arr[],int tar,int k,List<Integer> y,List<List<Integer>> x){
        if(tar<0)return;
        if(ind==n){
            if(tar==0 && y.size()==k){
                x.add(new ArrayList<>(y));
            }
                return;
        }
        y.add(arr[ind]);
        rec(ind+1,n,arr,tar-arr[ind],k,y,x);
        y.remove(y.size()-1);
        rec(ind+1,n,arr,tar,k,y,x);
        }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> x=new ArrayList<>();
        List<Integer> y=new ArrayList<>();
        int ub=Math.min(9,n);
        int arr[]=new int[ub];
        for(int i=1;i<=ub;i++)arr[i-1]=i;
        rec(0,ub,arr,n,k,y,x);
        return x;
    }
}