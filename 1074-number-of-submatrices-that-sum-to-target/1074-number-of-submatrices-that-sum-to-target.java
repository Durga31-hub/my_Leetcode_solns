class Solution {
    public int numSubmatrixSumTarget(int[][] mat, int tar) {
        int m=mat.length;
        int n=mat[0].length,co=0;
        for(int le=0;le<n;le++){
            int arr[]=new int[m];
            for(int ri=le;ri<n;ri++){
                for(int i=0;i<m;i++){
                    arr[i]+=mat[i][ri];
                }
                HashMap<Integer,Integer> mp=new HashMap<>();
                mp.put(0,1);
                int su=0;
                for(int i=0;i<m;i++){
                    su+=arr[i];
                    int ele=su-tar;
                    co+=mp.getOrDefault(ele,0);
                    mp.put(su,mp.getOrDefault(su,0)+1);
                }
            }
        }
        return co;
    }
}