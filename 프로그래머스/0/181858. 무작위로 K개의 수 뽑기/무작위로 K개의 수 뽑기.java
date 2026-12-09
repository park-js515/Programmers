class Solution {
    public int[] solution(int[] arr, int k) {
        boolean[] visited = new boolean[1_00_001];
        int[] answer = new int[k];
        for (int i = 1; i < k; i++) {
            answer[i] = -1;
        }
        
        int idx = 0;
        for (int i : arr) {
            if (!visited[i]) {
                visited[i] = true;
                answer[idx++] = i;
            }
            
            if (idx == k) {
                break;
            }
        }
        
        return answer;
    }
}