class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length(); i++){
            if(i%2==0){
                sb.append(s.charAt(i));
            }else{
                int c = (int)s.charAt(i)-'0' + (int)s.charAt(i-1);
                sb.append((char)c);
            }
        }
        return sb.toString();
    }
}