
class Solution {

    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

    public void solve(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (i == 0 || j == 0 || i == n - 1 || j == m - 1) {

                    if (board[i][j] == 'O') {
                        dfs(i, j, board);
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    public void dfs(int i, int j, char[][] board) {

        board[i][j] = '#';

        for (int k = 0; k < 4; k++) {

            int row = i + x[k];
            int col = j + y[k];

            if (isValid(row, col, board)) {
                dfs(row, col, board);
            }
        }
    }

    public boolean isValid(int row, int col, char[][] board) {

        int n = board.length;
        int m = board[0].length;

        if (row < 0 || row >= n || col < 0 || col >= m)
            return false;

        if (board[row][col] != 'O')
            return false;

        return true;
    }
}
