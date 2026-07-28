class Solution {
    public void swap(int i,int a,int[] nums){
        int t=nums[i];
        nums[i]=nums[a];
        nums[a]=t;
    }
    public void gen(int ind,int l,int[] nums,List<List<Integer>> x){
        if(ind==l){
            List<Integer> a=new ArrayList<>();
            for(int i:nums){
                a.add(i);
            }
            x.add(a);
            return;
        }
        for(int i=ind;i<l;i++){
            swap(i,ind,nums);
            gen(ind+1,l,nums,x);
            swap(i,ind,nums);
        }
     }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> l=new ArrayList<>();
        gen(0,nums.length,nums,l);
        return l;
    }
}



