class Solution {
    public int concatenatedBinary(int n) {
        long ans = 0;
        int mod = 1000000007;
        for(int i=1;i<=n;i++){
            int x = (int)(Math.log(i)/Math.log(2))+1;
            ans<<=x;
            ans|=i;
            ans%=mod;
        }
        return (int)ans;
    }
}