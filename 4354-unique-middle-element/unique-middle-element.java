class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n = nums.length;
        int v = nums[n / 2], c = 0;
        for (int num : nums) if (num == v) c++;
        return c == 1;
    }
}