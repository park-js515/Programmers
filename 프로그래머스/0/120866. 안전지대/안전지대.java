class Solution {
    int[][] d = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 0}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
    
    public int solution(int[][] board) {
        int n = board.length;
        boolean[][] visited = new boolean[n][n];
        int notSafe = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 0) continue;

                for (int r = 0; r < 9; r++) {
                    int dr = i + d[r][0];
                    int dc = j + d[r][1];
                    if (dr < 0 || dr >= n || dc < 0 || dc >= n || visited[dr][dc]) continue;
                    visited[dr][dc] = true;
                    notSafe++;
                }
            }
        }
        
        return n * n - notSafe;
    }
}