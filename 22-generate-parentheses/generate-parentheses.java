class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generate(n, n, ans, "");

        return ans;
    }

    private void generate(int o, int c, List<String> ans, String s) {
        if(o == 0 && c == 0) {
            ans.add(new String(s));
            return;
        } 
        if(o > 0) {
            generate(o - 1, c, ans, s + "(");
        }
        if(c > 0 && c > o) {
            generate(o, c - 1, ans, s + ")");
        }
    }
}