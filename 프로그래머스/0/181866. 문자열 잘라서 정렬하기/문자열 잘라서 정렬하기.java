import java.util.*;

class Solution {
    public String[] solution(String myString) {
        List<String> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < myString.length(); i++) {
            char ch = myString.charAt(i);
            if (ch != 'x') {
                sb.append(ch);
            } else {
                if (sb.length() > 0) {
                    list.add(sb.toString());
                    sb = new StringBuilder();
                }
            }
        }
        
        if (sb.length() > 0) {
            list.add(sb.toString());
        }
        
        Collections.sort(list);
        
        return list.toArray(String[]::new);
    }
}