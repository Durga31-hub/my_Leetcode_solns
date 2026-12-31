class Solution {
    public int[][] kClosest(int[][] po, int k) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[1]-b[1]));
        int n=po.length;
        for(int i=0;i<n;i++){
            int a=po[i][0];
            int b=po[i][1];
            int[] arr=new int[2];
            int dis=(a*a)+(b*b);
            arr[0]=i;
            arr[1]=dis;
            pq.add(arr);
        }
        int[][] ans=new int[k][2];
        for(int i=0;i<k;i++){
            int[] x=pq.remove();
            int ind=x[0];
            ans[i]=po[ind];
        }
        return ans;
    }
}
