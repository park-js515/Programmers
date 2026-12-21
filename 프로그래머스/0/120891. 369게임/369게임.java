class Solution {
    public int solution(int order) {
        int answer = 0;
        while (order > 0) {
            int r = order % 10;
            order /= 10;
            if (r  > 0 && r % 3 == 0) {
                answer++;
            }
        }
        
        return answer;
    }
}