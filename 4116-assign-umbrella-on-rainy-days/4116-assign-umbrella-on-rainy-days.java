class Solution {
    public String[] assignUmbrella(int[] ra) {
        int a=0,b=0;
        String[] ans=new String[ra.length];
        for(int i=0;i<ra.length-1;i++){
            String r="";
            if(ra[i]==1 && ra[i+1]==1){
                 if(a<=b){
                    r="Alice";
                    a++;
                 }
                 else{
                     r="Bob";
                     b++;
                 }
            }
            else if(ra[i]==1 && ra[i+1]==0){
                r="Bob";
                b++;
            }
            else if(ra[i]==0)r="None";
            ans[i]=r;
        }
        String r="";
        if(ra[ra.length-1]==1) r="Bob";
        else r="None";
        ans[ra.length-1]=r;
        return ans;
    }
}