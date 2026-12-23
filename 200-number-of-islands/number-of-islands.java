class Solution {

    int ans = 0;

    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

    public int numIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == '1' && vis[i][j] == false) {
                    dfs(i, j, grid, vis);
                    ans++;
                }
            }
        }

        return ans;
    }

    public void dfs(int i, int j, char[][] grid, boolean[][] vis) {

        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length
                || grid[i][j] == '0' || vis[i][j] == true) {
            return;
        }

        vis[i][j] = true;

        for (int k = 0; k < 4; k++) {

            int row = i + x[k];
            int col = j + y[k];

            dfs(row, col, grid, vis);
        }
    }
}