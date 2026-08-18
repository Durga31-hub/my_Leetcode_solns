class Solution {
    public void find(HashMap<Integer,Integer> sub,int nums[],int i,int k){
        for(int j=i;j<i+k;j++){
            int e=nums[j];
            if(sub.containsKey(e))sub.put(e,-1);
        }
        for(int j=i;j<i+k;j++){
            int e=nums[j];
            if(!sub.containsKey(e))sub.put(e,1);
        }
    }
    public int largestInteger(int[] nums, int k) {
        HashMap<Integer,Integer> sub=new HashMap<>();
        int mx=-1,n=nums.length;
        int i=0;
        for(i=0;i<k;i++){
            sub.put(nums[i],1);
        }
        for(int j=1;j<=n-k;j++){
            find(sub,nums,j,k);
        }
        for(Integer in:sub.keySet()){
            if(sub.get(in)==1)mx=Math.max(mx,in);
        }
        System.out.println(sub);
        return mx;
    }
}

