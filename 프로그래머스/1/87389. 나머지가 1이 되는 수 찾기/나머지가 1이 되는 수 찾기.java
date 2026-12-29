class Solution {
    public int solution(int n) {
        int answer = 1;
        for (int i = n - 1; i > 1; i--) {
            if (n % i == 1) {
                answer = i;
            }
        }
        
        return answer;
    }
}