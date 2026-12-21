class Solution {
    public int solution(int[] sides) {
        int answer = 1;
        int a = sides[0], b = sides[1], c = sides[2];
        if (a + b <= c) {
            answer = 2;
        }
        if (a + c <= b) {
            answer = 2;
        }
        if (b + c <= a) {
            answer = 2;
        }
        return answer;
    }
}