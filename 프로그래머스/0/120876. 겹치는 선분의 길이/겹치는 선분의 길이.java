class Solution {
    public int solution(int[][] lines) {
        int[] bucket = new int[404];
        for (int[] line : lines) {
            for (int i = line[0] * 2; i <= line[1] * 2; i++) {
                bucket[i + 200]++;
            }
        }
        int answer = 0;
        int t = 1;
        for (int i = 0; i < 404; i++) {
            if (bucket[i] > 1) {
                t++;
                continue;
            }
            answer += (t - 1) / 2;
            t = 1;
        }
        answer += (t - 1) / 2;
        
        return answer;
    }
}