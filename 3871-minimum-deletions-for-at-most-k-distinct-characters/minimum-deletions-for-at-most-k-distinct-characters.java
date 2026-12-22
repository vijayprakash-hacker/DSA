class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }

        Arrays.sort(arr);
        int ans = 0;
        for (int i = 25 - k; i >= 0; i--) {
            ans += arr[i];
        }

        return ans;
    }
}