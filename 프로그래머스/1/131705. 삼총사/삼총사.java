class Solution {
    public int solution(int[] number) {
        int answer = 0;
        int len = number.length;
        int sum = 0;
        
        for (int i = 0; i < len; i++) {
            sum += number[i];
            for (int j = i + 1; j < len; j++) {
                sum += number[j];
                for (int k = j + 1; k < len; k++) {
                    if (sum + number[k] == 0) answer++;                    
                }
                sum -= number[j];
            }
            sum -= number[i];
        }
        
        return answer;
    }
}