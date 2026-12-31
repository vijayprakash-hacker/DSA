class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] arr = new int[n + 1];

        for (int i = 0; i < n; i++) {
            arr[edges[i][0] - 1]++;
            arr[edges[i][1] - 1]++;
        }

        for (int i = 0; i <= n; i++) {
            if (arr[i] == n) return i + 1;
        }

        return -1;
    }
}