class Solution {
    public boolean check(int arr[],int k,int mid){
        int c=1;
        int s=0;
        for(int i:arr){
            if(s+i>mid){
                c++;
                s=i;
            }
            else s+=i;
        }
        if(c>k)return false;
        else return true;
    }

    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int l=0,r=0,ans=0;
        for(int i:nums){
            l=Math.max(l,i);
            r+=i;
        }
        while(l<=r){
          int mid=l+(r-l)/2;
          if(check(nums,k,mid)){
               ans=mid;
               r=mid-1;
          }
          else{
            l=mid+1;
          }
        } 
        return ans;
    }
}



