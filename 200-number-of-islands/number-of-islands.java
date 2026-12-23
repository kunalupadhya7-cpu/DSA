class Solution {

    int ans = 0;

    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

    boolean isValid(int row, int col, char[][] grid, boolean[][] vis) {

        if (row < 0 || col < 0 || row >= grid.length ||
            col >= grid[0].length || grid[row][col] == '0' ||
            vis[row][col] == true) {

            return false;
        }

        return true;
    }

    public int numIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == '1' && !vis[i][j]) {
                    dfs(i, j, grid, vis);
                    ans++;
                }
            }
        }

        return ans;
    }

    public void dfs(int i, int j, char[][] grid, boolean[][] vis) {

        vis[i][j] = true;

        for (int k = 0; k < 4; k++) {

            int row = i + x[k];
            int col = j + y[k];

            if (isValid(row, col, grid, vis)) {
                dfs(row, col, grid, vis);
            }
        }
    }
}