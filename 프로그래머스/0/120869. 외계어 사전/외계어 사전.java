class Solution {
    public int solution(String[] spell, String[] dic) {
        int answer = 2;
        int len = spell.length;
        
        point : for (String d : dic) {
            if (d.length() != len) {
                continue point;
            }
            for (String s : spell) {
                if (!d.contains(s)) {
                    continue point;
                }
            }
            
            answer = 1;
            break point;
        }
        
        return answer;
    }
}