
class Solution {
    static Boolean isSubsetSum(int arr[], int sum) {
        int n = arr.length;

        int[][] dp = new int[n][sum + 1];

        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(n - 1, sum, arr, dp);
    }

    static boolean solve(int index, int target,
                         int[] arr, int[][] dp) {

        if(target == 0) return true;

        if(index == 0) {
            return arr[0] == target;
        }

        if(dp[index][target] != -1) {
            return dp[index][target] == 1;
        }

        boolean notPick = solve(index - 1, target, arr, dp);

        boolean pick = false;

        if(arr[index] <= target) {
            pick = solve(index - 1, target - arr[index], arr, dp);
        }

        dp[index][target] = (pick || notPick) ? 1 : 0;

        return pick || notPick;
    }
}
