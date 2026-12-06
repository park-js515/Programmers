import java.util.*;

class Solution {
    public String[] solution(String[] strArr) {
        List<String> list = new ArrayList<>();
        for (String st : strArr) {
            if (!st.contains("ad")) {
                list.add(st);
            }
        }
        
        return list.stream().toArray(String[]::new);
    }
}