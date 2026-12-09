class Solution {
    private int power(int k) {
        int ret = 1;
        while (ret < k) {
            ret *= 2;
        }
        
        return ret;
    }
    
    public int[] solution(int[] arr) {
        int[] answer = new int[power(arr.length)];
        for (int i = 0; i < arr.length; i++) {
            answer[i] = arr[i];
        }
        
        return answer;
    }
}