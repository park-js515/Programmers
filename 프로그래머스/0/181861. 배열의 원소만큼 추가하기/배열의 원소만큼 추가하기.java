class Solution {
    public int[] solution(int[] arr) {
        int length = 0;
        for (int a : arr) {
            length += a;
        }
        
        int[] answer = new int[length];
        int idx = 0;
        for (int a : arr) {
            for (int i = 0; i < a; i++) {
                answer[idx++] = a;
            }
        }
        
        return answer;
    }
}