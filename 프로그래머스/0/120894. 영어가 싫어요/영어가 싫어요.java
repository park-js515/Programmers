import java.util.*;

class Solution {
    private final String[] NUM = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
    
    public long solution(String numbers) {
        long answer = 0;
        int len = numbers.length();
        int idx = 0;
        
        while (idx < len) {
            for (int i = 0; i < 10; i++) {
                if (numbers.startsWith(NUM[i])) {
                    answer *= 10;
                    answer += i;
                    numbers = numbers.substring(NUM[i].length());
                    idx += NUM[i].length();
                    break;
                }
            }
        }
        
        return answer;
    }
}