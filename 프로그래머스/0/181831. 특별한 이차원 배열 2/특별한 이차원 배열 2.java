class Solution {
    public int solution(int[][] arr) {
        int answer = 1;
        point : for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i][j] != arr[j][i]) {
                    answer = 0;
                    break point;
                }
            }
        }
        
        return answer;
    }
}