class Solution {

    public ArrayList<String> findPermutation(String s) {
        HashSet<String> set = new HashSet<>();
        permute(s, set, "");

        return new ArrayList<>(set);
    }

    private void permute(String s, HashSet<String> set, String t) {
        if (s.length() == 0) {
            set.add(t);
            return;
        }

        for (int i = 0; i < s.length(); i++) {
            permute(s.substring(0, i) + s.substring(i + 1),
                    set, t + s.charAt(i));
        }
    }
}