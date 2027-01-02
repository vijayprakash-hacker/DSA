class Solution {
    static int[][] dp;
    
    static int matrixMultiplication(int arr[]) {
        int n = arr.length;
        dp = new int[n][n];
        for (int i = 0; i < n; i++) Arrays.fill(dp[i], -1);
        
        return mcm(arr, 1, n - 1);
    }
    
    private static int mcm(int[] arr, int i, int j) {
        if (i == j) return 0;
        if (dp[i][j] != -1) return dp[i][j]; 
        
        int ans = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cost1 = mcm(arr, i, k);
            int cost2 = mcm(arr, k + 1, j);
            int cost3 = arr[i - 1] * arr[k] * arr[j];
            int result = cost1 + cost2 + cost3;
            ans = Math.min(result, ans);
        }
        
        return dp[i][j] = ans;
    }
}