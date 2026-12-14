class Solution {
    private final int[][] d = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    
    public int[][] solution(int n) {
        int max = n * n;
        int index = 1;
        int dir = 0;
        int r = 0, c = 0;
        int[][] answer = new int[n][n];

        while (index <= max) {
            answer[r][c] = index++;
            int dr = r + d[dir][0];
            int dc = c + d[dir][1];
            
            if (dr < 0 || dr >= n || dc < 0 || dc >= n || answer[dr][dc] != 0) {
                dir = (dir + 1) % 4;
                dr = r + d[dir][0];
                dc = c + d[dir][1];
            }
            
            r = dr;
            c = dc;
        }
        
        return answer;
    }
}