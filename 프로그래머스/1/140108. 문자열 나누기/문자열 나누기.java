class Solution {
    public int solution(String s) {
        int a = 0;
        int b = 0;
        char c = '-';
        int answer = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (c == '-') {
                c = ch;
                a = 1;
                continue;
            }
            
            if (ch == c) {
                a++;
            } else {
                b++;
                if (a == b) {
                    c = '-';
                    answer++;
                    a = 0;
                    b = 0;
                }
            }
        }
        
        if (a > 0) answer++;
        
        return answer;
    }
}