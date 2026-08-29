class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)return nums[0];
        int tab[]=new int[n];
       // tab[i]...ever contains max sum so far...not at one ind greater other smaller
        tab[0]=nums[0];
        tab[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int take=nums[i]+tab[i-2];
            int nt=tab[i-1];
            tab[i]=Math.max(take,nt);
        }
        return tab[n-1];
    }
}