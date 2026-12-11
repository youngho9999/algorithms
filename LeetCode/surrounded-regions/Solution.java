import java.util.Arrays;

class Solution {

    static int[] dI = {0,1,0,-1};
    static int[] dJ = {1,0,-1,0};
    static int m;
    static int n;

    public void solve(char[][] board) {
        m = board.length;
        n = board[0].length;

        int[][] visited = new int[m][n];

        for(int i = 0; i < m ; i++) {
            for(int j  = 0; j < n; j++) {
                if(i == 0 || i == m-1 || j == 0 || j == n-1) {
                    if(board[i][j] == 'O')
                        dfs(i,j, board, visited);
                }

            }
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(board[i][j] == 'X') {
                    continue;
                }

                if(visited[i][j] != 1) {
                    board[i][j] = 'X';
                }
            }
        }


    }

    public void dfs(int i, int j, char[][] board, int[][] visited) {
        visited[i][j] = 1;

        for(int k = 0 ; k < 4 ; k++) {

            int nI = i + dI[k];
            int nJ = j + dJ[k];

            if(nI < 0 || nI == m || nJ < 0 || nJ == n) {
                continue;
            }

            if(board[nI][nJ] == 'X') {
                continue;
            }

            if(visited[nI][nJ] == 1) {
                continue;
            }

            dfs(nI,nJ, board, visited);

        }
    }
}
