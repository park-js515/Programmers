import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int len = id_list.length;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < len; i++) {
            map.put(id_list[i], i);
        }
        
        boolean[][] matrix = new boolean[len][len];
        for (String r : report) {
            String[] splited = r.split(" ");
            int from = map.get(splited[0]);
            int to = map.get(splited[1]);
            matrix[from][to] = true;
        }
        
        int[] bucket = new int[len];
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (matrix[i][j]) bucket[j]++;
            }
        }
        
        boolean[] arrest = new boolean[len];
        for (int i = 0; i < len; i++) {
            if (bucket[i] >= k) arrest[i] = true;
        }
            
        int[] answer = new int[len];
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (matrix[i][j] && arrest[j]) {
                    answer[i]++;
                }
            }
        }
        
        return answer;
    }
}