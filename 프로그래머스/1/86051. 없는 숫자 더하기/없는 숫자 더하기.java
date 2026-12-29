class Solution {
    public int solution(int[] numbers) {
        boolean[] visited = new boolean[10];
        int answer = 45;
        for (int num : numbers) {
            if (!visited[num]) {
                visited[num] = true;
                answer -= num;
            }
        }
        
        return answer;
    }
}