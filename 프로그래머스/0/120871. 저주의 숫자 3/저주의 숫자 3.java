class Solution {
    private boolean check1(int a) {
        return a % 3 == 0;
    }
    
    private boolean check2(int a) {
        while (a > 0) {
            int c = a % 10;
            if (c == 3) {
                return true;
            }
            a /= 10;
        }
        
        return false;
    }
    
    public int solution(int n) {
        int answer = 0;
        for (int i = 0; i < n; i++) {
            answer++;
            
            while (check1(answer) || check2(answer)) {
                answer++;
            }
        }
        
        return answer;
    }
}