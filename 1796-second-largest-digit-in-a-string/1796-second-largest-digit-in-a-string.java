class Solution {
    public int secondHighest(String s) {
        int fi=-1,si=-1,n=s.length();
        for(int i=0;i<n;i++){
            if(!Character.isDigit(s.charAt(i)))continue;
            int num=s.charAt(i)-'0';
            if(num>fi && (num>si||fi==-1)){
                si=fi;
                fi=num;
            }
            else if(num<fi && num>si){
                si=num;
            }
        }
        return si;
    }
}