class Solution {
    private double op(int[] dot1, int[] dot2) {
        double dx = (double) (dot1[0] - dot2[0]);
        double dy = (double) (dot1[1] - dot2[1]);
        
        return dx / dy;
    }
    
    public int solution(int[][] dots) {
        int answer = 0;
        boolean[] visited = new boolean[4];
        point : for (int i = 0; i < 4; i++) {
            visited[i] = true;
            for (int j = i + 1; j < 4; j++) {
                visited[j] = true;
                int index1 = -1;
                int index2 = -1;
                for (int a = 0; a < 4; a++) {
                    if (!visited[a]) {
                        if (index1 == -1) {
                            index1 = a;
                        } else {
                            index2 = a;
                        }
                    }
                }
                
                if (op(dots[i], dots[j]) == op(dots[index1], dots[index2])) {
                    answer = 1;
                    break point;
                }
                
                visited[j] = false;
            }
            visited[i] = false;
        }
        
        return answer;
    }
}