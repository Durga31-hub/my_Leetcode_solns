class Solution {
    public boolean isBoomerang(int[][] pts) {
        int x1=pts[0][0];
        int y1=pts[0][1];
        int x2=pts[1][0];
        int y2=pts[1][1];
        int x3=pts[2][0];
        int y3=pts[2][1];
        //if 2 liens equals means lsoppes eq m1=m2
        int m1=(y2-y1)*(x3-x1);
        int m2=(y3-y1)*(x2-x1);
        if(m1==m2)return false;
        return true;
       }
    }