class Solution {
    public int minFlips(int a, int b, int c) {
        int flip = 0;
        while(a!=0 || b!=0 || c!=0){
            int lasta = a&1;
            int lastb = b&1;
            int lastc = c&1;
            if(lastc==1){
                if(lasta==0 && lastb==0){
                    flip++;
                }
            }
            else{
                if(lasta==1){
                    flip++;
                }
                if(lastb==1){
                    flip++;
                }
            }
            a=a>>1;
            b=b>>1;
            c=c>>1;
        }
        return flip;
    }
}