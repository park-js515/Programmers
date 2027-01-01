class Solution {
    private final String[] A = {"aya", "ye", "woo", "ma"};
    boolean[] visited;
    
    public int solution(String[] babbling) {
        int answer = 0;
        for (String b : babbling) {
            int idx = 0;
            String s = new String(b);
            visited = new boolean[4]; // 까먹은 위치
            point1 : while (idx < b.length()) {
                point2 : for (int i = 0; i < 4; i++) {
                    String a = A[i];
                    if (s.startsWith(a)) {
                        if (visited[i]) continue point2;
                        visited = new boolean[4];
                        visited[i] = true;
                        s = s.substring(a.length());
                        idx += a.length();
                        continue point1;
                    }
                }
                break;
            }
            
            if (idx == b.length()) answer++;
        }
        
        return answer;
    }
}