class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length, m = operations.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) map.put(nums[i], i);
        
        for (int i = 0; i < m; i++) {
            nums[map.get(operations[i][0])] = operations[i][1];
            map.put(operations[i][1], map.get(operations[i][0]));
            map.remove(operations[i][0]);
        }

        return nums;
    }
}