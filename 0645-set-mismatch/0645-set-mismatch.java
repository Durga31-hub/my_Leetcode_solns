class Solution {
    public int[] findErrorNums(int[] nums) {
        int a[]=new int[2];
        Set<Integer> x=new HashSet<>();
        int ts=0;
        int n=nums.length;
        int s=(n*(n+1))/2;
        for(int i:nums){
            if(x.add(i))ts+=i;
            else a[0]=i;
        }
        a[1]=s-ts;
        return a;
    }
}