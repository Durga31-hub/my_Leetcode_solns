class Solution {
    public int[] constructRectangle(int area) {
        int[] x=new int[2];
        int md=Integer.MAX_VALUE,ml=0,mw=0;
        for(int i=1;i*i<=area;i++){
            if(area%i==0){
                int a=area/i;
                int b=i;
                int diff=Math.abs(a-b);
                if(a>=b && diff<md){
                    ml=a;
                    mw=b;
                    md=diff;
                }
            }
        }
        x[0]=ml;
        x[1]=mw;
        return x;
    }
}