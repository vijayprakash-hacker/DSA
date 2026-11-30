class Solution {
    public int countValidStrings(int n, int k) {
        double MOD = 1000000007, ans = 1;
        for(int i = 0; i < k; i++) ans = ans * 26 % MOD;
        for(int i = 0; i < n - k; i++) ans = ans * 25 % MOD;
        return (int) ans;
    }
}