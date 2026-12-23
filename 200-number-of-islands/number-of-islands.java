
class Solution {

    int ans = 0;

    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == '1' && !visited[i][j]) {

                    ans++;
                    f(i, j, grid, visited);
                }
            }
        }

        return ans;
    }

    public void f(int i, int j, char[][] grid, boolean[][] visited) {

        // Boundary and stopping conditions
        if (i < 0 || j < 0 ||
            i >= grid.length || j >= grid[0].length ||
            grid[i][j] == '0' || visited[i][j]) {
            return;
        }

        visited[i][j] = true;

        // Explore all four directions
        f(i - 1, j, grid, visited); // Up
        f(i + 1, j, grid, visited); // Down
        f(i, j - 1, grid, visited); // Left
        f(i, j + 1, grid, visited); // Right
    }
}
