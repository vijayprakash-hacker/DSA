class Solution {
    public int findMirrorException(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            int r = 0;

            while (n > 0) {
                r = r * 10 + n % 10;
                n /= 10;
            }

            for (int j = 0; j < nums.length; j++) {
                if (r == nums[j]) break;
                if(j == nums.length -1) return nums[i];
            }
        }

        return -1;
    }
}