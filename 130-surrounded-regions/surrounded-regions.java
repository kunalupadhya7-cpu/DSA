class Solution {
    int [] x = {-1,1,0,0};
    int [] y = {0,0,-1,1};

    public void solve(char[][] board) {

        int n=board.length;
        int m=board[0].length;
        boolean [][] vis = new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 || j==0 || i==n-1 || j==m-1){
                    if(board[i][j]=='O'){
                         dfs(i,j,board,vis);
                    }
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==false && board[i][j]=='O'){
                    board[i][j]='X';

                }
            }
        }

        return;
        
    }

    public void dfs (int i,int j ,char[][] board ,boolean[][] vis){

        vis[i][j]=true;

        for(int k=0;k<4;k++){

            int row = i+x[k];
            int col = j+y[k];

            if(isValid(row,col,board,vis)==true ){
                dfs(row,col,board,vis);
            }
        }

    }

    public boolean isValid(int row,int col, char[][] board , boolean[][] vis){

        int n=board.length;
        int m=board[0].length;

        if(row<0 || row>n-1 || col<0 || col>m-1) return false;

        if(board[row][col]=='X') return false;

        if(vis[row][col]==true) return false;

        return true;
    
    }
}