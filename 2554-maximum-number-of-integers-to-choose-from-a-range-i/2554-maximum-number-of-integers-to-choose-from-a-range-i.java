class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        TreeSet<Integer> x=new TreeSet<>();
        TreeSet<Integer> b=new TreeSet<>();
        for(int i=0;i<banned.length;i++){
            b.add(banned[i]);
        }
        for(int i=1;i<=n;i++){
            if(!b.contains(i))x.add(i);
        }
         long s=0;
        int c=0;
        int len=x.size();
        for(int num:x){
            if(s+num<=maxSum){
                s+=num;
                c++;
            }
            else{
                break;
            }
        }
        return c;
    }
}