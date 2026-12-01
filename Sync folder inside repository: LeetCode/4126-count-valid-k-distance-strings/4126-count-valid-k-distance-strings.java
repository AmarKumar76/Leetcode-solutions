
class Solution {
    public int countValidStrings(int n, int k) {
        long MOD = 1_000_000_007;
        long ans = 1;

        for (int i = 0; i < k; i++) {
            ans = (ans * 26) % MOD;
        }

        for (int i = k; i < n; i++) {
            ans = (ans * 25) % MOD;
        }

        return (int) ans;
    }
}
