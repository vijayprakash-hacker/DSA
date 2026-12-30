class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if(!map.containsKey(arr[i])) map.put(arr[i], 0);
            map.put(arr[i], map.get(arr[i]) + 1);
        }

        int c = 0;
        for (int i = 0; i < n; i++) {
            if (map.get(arr[i]) == 1) c++;
            if (c == k) return arr[i];
        }

        return "";
    }
}