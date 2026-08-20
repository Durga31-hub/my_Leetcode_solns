class Solution {
    public int maximum69Number (int num) {
        StringBuilder sb=new StringBuilder();
        while(num!=0){
            int rem=num%10;
            sb.append(rem);
            num/=10;
        }
        sb.reverse();
        int n=sb.length();
        for(int i=0;i<n;i++){
            if(sb.charAt(i)=='6'){
                sb.setCharAt(i,'9');
                break;
            }
        }
        num=0;
        for(int i=0;i<n;i++){
            num=(num*10)+(sb.charAt(i)-'0');
        }
        return num;
    }
}