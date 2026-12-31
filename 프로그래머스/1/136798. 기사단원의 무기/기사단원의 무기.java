class Solution {
    private int getPower(int n) {
        int ret = 0;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                if (i * i != n) {
                    ret += 2;
                } else {
                    ret += 1;
                }
            }
        }
        
        return ret;
    }
    
    public int solution(int number, int limit, int power) {
        int answer = 0;
        for (int i = 1; i <= number; i++) {
            int p = getPower(i);
            if (p <= limit) {
                answer += p;
            } else {
                answer += power;
            }
        }
        
        return answer;
    }
}