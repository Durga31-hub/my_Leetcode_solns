class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        Deque<Integer> dq=new ArrayDeque<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(!dq.isEmpty() && dq.peekFirst()<=i-k)dq.pollFirst();
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[i])dq.pollLast();
            dq.offerLast(i);
            if(i>=k-1)ans.add(dq.peekFirst());
        }
        int j=0;
        int an[]=new int[ans.size()];
        for(int i:ans){
            an[j]=nums[i];
            j++;
        }
        return an;
    }
}





