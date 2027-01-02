import java.util.*;

class Solution {
    char[][] pair = {{'R', 'T'}, {'C', 'F'}, {'J', 'M'}, {'A', 'N'}};
    
    public String solution(String[] survey, int[] choices) {
        int len = survey.length;
        Map<Character, Integer> map = new HashMap<>();
        for (char[] c : pair) {
            map.put(c[0], 0);
            map.put(c[1], 0);
        }
        
        for (int i = 0; i < len; i++) {
            String s = survey[i];
            int choice = choices[i];
            char a = s.charAt(0);
            char b = s.charAt(1);
            
            if (choice <= 4) {
                map.put(a, map.get(a) + 4 - choice);
            } else {
                map.put(b, map.get(b) + choice - 4);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for (char[] c : pair) {
            int val1 = map.get(c[0]);
            int val2 = map.get(c[1]);
            
            if (val1 >= val2) {
                sb.append(c[0]);
            } else {
                sb.append(c[1]);
            }
        }
        
        return sb.toString();
    }
}