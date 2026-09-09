class Solution {
    /*static int max(int arr[],int s,int n){
        int m=arr[s];
        for(int i=s+1;i<=n;i++){
            if(arr[i]>m)m=arr[i];
        }
        return m;
    }*/
    public int trap(int[] height) {
        int l=height.length;
        int lm[]=new int[l];
        int rm[]=new int[l];
        lm[0]=height[0];
        for(int i=1;i<l;i++){
            lm[i]=Math.max(lm[i-1],height[i]);
        }
        rm[l-1]=height[l-1];
        for(int i=l-2;i>=0;i--){
            rm[i]=Math.max(rm[i+1],height[i]);
        }
        int s=0;
        for(int i=0;i<l;i++){
            int m=Math.min(lm[i],rm[i]);
            m=m-height[i];
             if(m>0){
                s=s+m;
             }
         }
         return s;
    }
}