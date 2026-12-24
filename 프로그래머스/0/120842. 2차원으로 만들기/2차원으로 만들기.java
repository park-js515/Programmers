class Solution {
    public int[][] solution(int[] num_list, int n) {
        int len = num_list.length;
        int m = len / n;
        int[][] answer = new int[m][n];
        
        for (int i = 0; i < len; i++) {
            int r = i / n;
            int c = i % n;
            answer[r][c] = num_list[i];
        }
        return answer;
    }
}