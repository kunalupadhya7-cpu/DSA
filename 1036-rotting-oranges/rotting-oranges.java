class Solution {

    int[] x = { -1, 1, 0, 0 };
    int[] y = { 0, 0, -1, 1 };

    class Pair {
        int i;
        int j;

        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public boolean isValid(int row, int col, int[][] grid) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0
                || grid[row][col] == 2)
            return false;
        return true;
    }

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new ArrayDeque<>();
        int fresh = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new Pair(i, j));
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        if(q.isEmpty() && fresh==0) return 0;
        if(q.isEmpty()) return -1;
        if(fresh==0) return 0;

        int min = 0;

        while (!q.isEmpty() && fresh>0) {

            int levelSize = q.size();

            while (levelSize > 0) {

                Pair p = q.poll();

                for (int k = 0; k < 4; k++) {
                    int row = p.i + x[k];
                    int col = p.j + y[k];

                    if (isValid(row, col, grid)) {
                        q.offer(new Pair(row, col));
                        fresh--;
                        grid[row][col] = 2;
                    }
                }

                levelSize--;

            }

            min = min + 1;

        }

        if(fresh>0) return -1;
        else return min;

    }
}