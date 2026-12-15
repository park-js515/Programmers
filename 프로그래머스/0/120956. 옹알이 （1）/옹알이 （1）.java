class Solution {
    private final String[] bla = {"aya", "ye", "woo", "ma"};
    
    public int solution(String[] babbling) {
        int answer = 0;
        point1 : for (String st : babbling) {
            int len = st.length();
            int idx = 0;
            point2 : while (idx < len) {
                for (String b : bla) {
                    if (st.startsWith(b)) {
                        st = st.substring(b.length());
                        idx += b.length();
                        continue point2;
                    }
                }
                continue point1;
            }
            answer++;
        }
        
        
        return answer;
    }
}