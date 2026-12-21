class Solution {
    int[] dp;

    public int jump(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp,-1);
        
        return jump(0, nums);
    }

    private int jump(int p, int[] nums) {
        int n = nums.length;
        if (p >= n - 1) return 0;
        if (dp[p] != -1) return dp[p];

        int minSteps = n;
        for (int i = 1; i <= nums[p]; i++) {
            minSteps = Math.min(minSteps, 1 + jump(p + i, nums));
        }

        return dp[p] = minSteps;
    }
}