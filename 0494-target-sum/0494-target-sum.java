class Solution {
    public int co;
    public void func(int ind,int n,int sum,int arr[],int tar){
       if(ind>n)return;
       if(ind==n && sum==tar){
           co++;
       }
       if(ind==n)return;
       func(ind+1,n,sum+arr[ind],arr,tar);
       func(ind+1,n,sum-arr[ind],arr,tar);
    }
    public int findTargetSumWays(int[] arr, int tar) {
        // code here
        int n=arr.length;
        int sum=0;
        co=0;
        func(0,n,sum,arr,tar);
        return co;
    }
}
