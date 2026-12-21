class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        int gap = 100;
        for (int a : array) {
            int temp = Math.abs(a - n);
            if (temp < gap) {
                gap = temp;
                answer = a;
            } else if (temp == gap && answer > a) {
                answer = a;
            } 
        }
        
        return answer;
    }
}