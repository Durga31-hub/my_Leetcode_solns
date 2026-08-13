class Solution {
    public int totalHammingDistance(int[] nums) {
        int n=nums.length;
        int ma=1,s=0;
        for(int i=0;i<32;i++){
            int o=0;
            if(i!=0)ma=ma<<1;
            for(int ele:nums){
                int ans=ele & ma;
                if(ans!=0)o++;
            }
            int z=n-o;
            s+=(o*z);
        }
        return s;
    }
}