class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();

        Map<Character, Set<Character>> map = new HashMap<>();
        for (int i = 0; i < mappings.length; i++) {
            if (!map.containsKey(mappings[i][0])) {
                map.put(mappings[i][0], new HashSet<>());
            }
            map.get(mappings[i][0]).add(mappings[i][1]);
        }

        for (int i = 0; i <= n - m; i++) {
            boolean check = true;
            for (int j = i; j < i + m; j++) {
                char a = s.charAt(j);
                char b = sub.charAt(j - i);
                if (a != b) {
                    if (!map.containsKey(b) || !map.get(b).contains(a)) {
                        check = false;
                        break;
                    }
                }
            }
            if (check) return true;
        }

        return false;
    }
}