import java.util.*;

class Solution {
    public String[] solution(String myStr) {
        String[] splited = myStr.split("[a-c]");
        List<String> list = new ArrayList<>();
        for (String s : splited) {
            if (s.length() > 0) {
                list.add(s);
            }
        }
        
        return !list.isEmpty() ? list.toArray(String[]::new) : new String[] {"EMPTY"};
    }
}