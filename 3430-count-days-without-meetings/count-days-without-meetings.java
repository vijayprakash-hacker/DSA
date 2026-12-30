class Solution {
    public int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        int ans = 0, p = 0;

        for (int i = 0; i < meetings.length; i++) {
            int s = meetings[i][0], e = meetings[i][1];
            if (s > p) {
                ans += s - p - 1;
                p = e;
            } else if (p < e){
                p = e;
            }
        }

        if (days > p) ans += days - p;
        return ans;
    }
}