class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> li=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        int st=0,en=0,n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]-1==nums[i-1]){
                en=i;
            }
            else{
                if(st==en||st>en){
                    sb.append(nums[st]);
                    li.add(sb.toString());
                }
                else{
                    sb.append(nums[st]);
                    sb.append("->");
                    sb.append(nums[en]);
                    li.add(sb.toString());
                }
                st=i;
                sb=new StringBuilder();
            }
        }
        if(en<n){
            if(en<st)en=st;
            if(st==en){
                sb.append(nums[st]);
                li.add(sb.toString());
            }
            else {
                    sb.append(nums[st]);
                    sb.append("->");
                    sb.append(nums[en]);
                    li.add(sb.toString());
            }
        }
        return li;
    }
}