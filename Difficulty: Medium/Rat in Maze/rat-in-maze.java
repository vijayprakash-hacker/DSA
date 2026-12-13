
class Solution {
    public ArrayList<String> ratInMaze(int[][] maze) {
        int n = maze.length, m = maze[0].length;
        boolean[][] visited = new boolean[n][m];
        ArrayList<String> ans = new ArrayList<>();

        if (maze[0][0] == 0) return ans;

        return path(maze, n, m, 0, 0, visited, ans, "");
    }

    private ArrayList<String> path(int[][] maze, int n, int m,
        int i, int j, boolean[][] visited, ArrayList<String> ans, String s) {

        if (i >= n || j >= m || i < 0 || j < 0) return ans;
        if (maze[i][j] == 0 || visited[i][j]) return ans;

        if (i == n - 1 && j == m - 1) {
            ans.add(s);
            return ans;
        }

        visited[i][j] = true;

        path(maze, n, m, i, j + 1, visited, ans, s + "R");
        path(maze, n, m, i, j - 1, visited, ans, s + "L");
        path(maze, n, m, i + 1, j, visited, ans, s + "D");
        path(maze, n, m, i - 1, j, visited, ans, s + "U");

        visited[i][j] = false;

        Collections.sort(ans);
        return ans;
    }
}
