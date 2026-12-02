class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < pairs.size(); i++) {
            int a = pairs.get(i).get(0);
            int b = pairs.get(i).get(1);

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] vis = new boolean[n];
        char[] swap = s.toCharArray();

        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                Queue<Integer> q = new LinkedList<>();
                ArrayList<Integer> ans = new ArrayList<>();
                ArrayList<Character> chars = new ArrayList<>();

                q.add(i);

                while(!q.isEmpty()) {
                    int curr = q.remove();

                    if(!vis[curr]) {
                        vis[curr] = true;
                        ans.add(curr);
                        chars.add(swap[curr]);

                        for(int j = 0; j < adj.get(curr).size(); j++) {
                            q.add(adj.get(curr).get(j));
                        }
                    }
                }

                Collections.sort(ans);
                Collections.sort(chars);

                for(int j = 0; j < ans.size(); j++) {
                    swap[ans.get(j)] = chars.get(j);
                }
            }
        }

        return String.valueOf(swap);
    }
}