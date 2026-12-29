class Solution {
    public int solution(int num) {
        long t = num;
        int answer = 0;
        while (t != 1 && answer < 500) {
            answer++;
            
            if (t % 2 == 0) {
                t /= 2;
            } else {
                t = t * 3 + 1;
            }
        }
        
        if (t == 1) return answer;
        return -1;
    }
}