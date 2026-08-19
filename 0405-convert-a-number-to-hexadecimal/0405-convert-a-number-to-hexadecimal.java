class Solution {
    public String toHex(int num) {
             StringBuilder sb=new StringBuilder();
             char arr[]="0123456789abcdef".toCharArray();
             if(num==0)return "0";
             while(num!=0){
                int di=num&15;
                char d=arr[di];
                sb.append(d);
                num>>>=4;
             }
             return sb.reverse().toString();
    }
}
