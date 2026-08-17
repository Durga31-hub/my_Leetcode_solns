class Solution {
    public void rec(int ind,int n,int arr[],int tar,List<Integer> y,List<List<Integer>> x){
        if(tar<0)return;
        if(ind==n){
            if(tar==0){
                x.add(new ArrayList<>(y));
            }
                return;
        }
        y.add(arr[ind]);
        rec(ind,n,arr,tar-arr[ind],y,x);
        y.remove(y.size()-1);
        rec(ind+1,n,arr,tar,y,x);
    }
    public List<List<Integer>> combinationSum(int[] cd, int tar) {
        List<List<Integer>> x=new ArrayList<>();
        List<Integer> y=new ArrayList<>();
        rec(0,cd.length,cd,tar,y,x);
        return x;
    }
}









