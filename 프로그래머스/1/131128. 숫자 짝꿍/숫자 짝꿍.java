import java.util.*;

class Solution {
    public String solution(String X, String Y) {
        int[] bucket1 = new int[10];
        int[] bucket2 = new int[10];
        int[] bucket = new int[10];
        for (int i = 0; i < X.length(); i++) {
            bucket1[X.charAt(i) - '0']++;
        }
        
        for (int i = 0; i < Y.length(); i++) {
            bucket2[Y.charAt(i) - '0']++;
        }
        
        for (int i = 0; i < 10; i++) {
            bucket[i] = Math.min(bucket1[i], bucket2[i]);
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 9; i >= 0; i--) {
            char ch = (char) ('0' + i);
            for (int j = 0; j < bucket[i]; j++) {
                sb.append(ch);
            }
        }
        
        if (sb.length() == 0) return "-1";
        if (sb.charAt(0) == '0') return "0";
        
        return sb.toString();
    }
}