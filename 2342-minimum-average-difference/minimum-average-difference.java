class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) prefix[i] = prefix[i - 1] + nums[i];

        long min = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long left = prefix[i] / (i + 1);
            long right = (i == n - 1) ? 0 : (prefix[n - 1] - prefix[i]) / (n - i - 1);
            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}