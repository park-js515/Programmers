class Solution {
    public int[] solution(int[] arr) {
        int len = arr.length;
        if (len == 1) {
            return new int[] {-1};
        }
        
        int[] answer = new int[len - 1];
        int idx = 0;
        for (int i = 1; i < len; i++) {
            if (arr[idx] > arr[i]) {
                idx = i;
            }
        }
        
        
        int a = 0;
        for (int i = 0; i < len; i++) {
            if (i != idx) {
                answer[a++] = arr[i];
            }
        }
        
        return answer;
    }
}