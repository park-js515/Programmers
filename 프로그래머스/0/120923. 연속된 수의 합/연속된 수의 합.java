class Solution {
    public int[] solution(int num, int total) {
        int[] answer = new int[num];
        int sum = (num * (num + 1)) / 2;
        int start = 1;
        while (sum != total) {
            if (sum > total) {
                sum -= num;
                start--;
            } else {
                sum += num;
                start++;
            }
        }
        
        for (int i = 0; i < num; i++) {
            answer[i] = start++;
        }
        
        return answer;
    }
}