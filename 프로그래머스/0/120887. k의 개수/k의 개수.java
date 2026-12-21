class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        for (int a = i; a <= j; a++) {
            int t = a;
            while (t > 0) {
                int temp = t % 10;
                t /= 10;
                if (temp == k) {
                    answer++;
                }
            }
        }
        
        return answer;
    }
}