class Solution {
    private boolean isSquare(int n) {
        return (int) (Math.pow((int) Math.sqrt(n), 2)) == n;
    }
    
    public int solution(int left, int right) {
        int answer = 0;
        for (int i = left; i <= right; i++) {
            if (isSquare(i)) {
                answer -= i;
            } else {
                answer += i;
            }
        }
        
        return answer;
    }
}