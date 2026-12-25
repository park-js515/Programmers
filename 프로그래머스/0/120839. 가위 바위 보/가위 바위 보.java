import java.util.*;

class Solution {
    private Map<String, String> map = new HashMap<>() {{
        put("2", "0");
        put("0", "5");
        put("5", "2");
    }};
    
    public String solution(String rsp) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rsp.length(); i++) {
            sb.append(map.get(rsp.substring(i, i + 1)));   
        }
        
        return sb.toString();
    }
}