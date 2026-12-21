import java.util.*;

class Solution {
    private final Map<String, int[]> map = new HashMap<>() {{
        put("up", new int[] {0, 1});
        put("down", new int[] {0, -1});
        put("left", new int[] {-1, 0});
        put("right", new int[] {1, 0});
    }};
    
    public int[] solution(String[] keyinput, int[] board) {
        int n = board[0] / 2;
        int m = board[1] / 2;
        int r = 0;
        int c = 0;
        
        for (String ki : keyinput) {
            int[] d = map.get(ki);
            int dr = r + d[0];
            int dc = c + d[1];
            
            if (dr < -n || dr > n || dc < -m || dc > m) continue;
            r = dr;
            c = dc;
        }
        
        return new int[] {r, c};
    }
}