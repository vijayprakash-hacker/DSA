class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int first = -1, second = -1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int k = c - '0';
                if (first < k) {
                    second = first;
                    first = k;
                } else if (second < k && k != first) {
                    second = k;
                }
            }
        }

        return second;
    }
}

