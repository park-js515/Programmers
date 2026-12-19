class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        int a = sides[0], b = sides[1];
        boolean[] visited = new boolean[2001];
        for (int c = 1; c <= 2000; c++) {
            if (a + b <= c) continue;
            if (a + c <= b) continue;
            if (b + c <= a) continue;
            
            answer++;
        }
        
        return answer;
    }
}