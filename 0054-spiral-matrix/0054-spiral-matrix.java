class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        int r=mat.length;
        int c=mat[0].length;
        List<Integer> li=new ArrayList<>();
        int fr=0,lc=c-1,lr=r-1,fc=0;
        while(fr<=lr && fc<=lc){
        for(int i=fc;i<=lc;i++){
            li.add(mat[fr][i]);
        }
        fr++;
        for(int i=fr;i<=lr;i++){
            li.add(mat[i][lc]);
        }
        lc--;
        if(fr<=lr){
        for(int i=lc;i>=fc;i--){
            li.add(mat[lr][i]);
        }
        lr--;
        }
        if(fc<=lc){
        for(int i=lr;i>=fr;i--){
            li.add(mat[i][fc]);
        } 
        fc++;
        }
    }
    return li;
    }
}