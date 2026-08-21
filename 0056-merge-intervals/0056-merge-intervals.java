class Solution {
    public int[][] merge(int[][] intervals) {
        int r=intervals.length;
        if(r==1)return intervals;
        int i=1;
        ArrayList<Integer> li=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
         int s=intervals[0][0];
         int e=intervals[0][1];
        while(i<r){
            if(intervals[i][0]<=e){
                e=Math.max(e,intervals[i][1]);
            }
            else{
                li.add(s);
                li.add(e);
                s=intervals[i][0];
                e=intervals[i][1];
            }
            i++;
        }
        li.add(s);
        li.add(e);
        int[][] n=new int[li.size()/2][2];
        int j=0;
        for(int k=0;k<li.size();k=k+2){
            n[j][0]=li.get(k);
            n[j][1]=li.get(k+1);
            j++;
        }
        return n;
    }
}