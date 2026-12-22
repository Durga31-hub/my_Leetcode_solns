class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int n=arr.length;
        int mx=arr[0],mi=arr[0],me=arr[0];
        int max_cs=0,min_cs=0,tot_sum=0;
        for(int i=0;i<n;i++){
            //normal kadande for max_sum
            if(max_cs+arr[i]<arr[i]){
                max_cs=arr[i];
            }
            else max_cs+=arr[i];
            mx=Math.max(mx,max_cs);

            //kande for min_sum
            if(min_cs+arr[i]<arr[i]){
                min_cs+=arr[i];
            }
            else min_cs=arr[i];
            mi=Math.min(mi,min_cs);
            //if all ele in arr are neg,return maxele in arr
            me=Math.max(me,arr[i]);
            tot_sum+=arr[i];
        }
        if(mx<0)return me;
        return Math.max(mx,tot_sum-mi);
    }
}