class Solution {
    public int longestConsecutive(int[] n) {
        //it takes o(log N) bcz of TreeSet
       /* TreeSet<Integer> x=new TreeSet<>();
        for(int i:n)x.add(i);
        int nums[]=new int[n.length];
        int j=0;
        System.out.println(x);
        for(Integer i:x)nums[j++]=i;
        int mx=1,c=1;
        if(nums.length==1||nums.length==0)return nums.length;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i+1]-nums[i]==1){
                c++;
                mx=Math.max(mx,c);
            }
            else{
                c=1;
            }
        }
        return mx;*/
        
        //o(n) approach 
        HashSet<Integer> s=new HashSet<>();
        for(int i:n)s.add(i);
        int mx=0;
        for(int x:s){
            if(!s.contains(x-1)){
                int curr=x;
                int c=1;
                while(s.contains(curr+1)){
                    c++;
                    curr++;
                }
                mx=Math.max(c,mx);
            }
        }
        return mx;
    }
}
