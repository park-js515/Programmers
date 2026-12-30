class Solution {
    public String solution(String s) {
        int len = s.length();
        int half = len / 2;
        int a, b;
        if (len % 2 == 0) {
            a = half - 1;
            b = half + 1;
        } else {
            a = half;
            b = half + 1;
        }
        
        return s.substring(a, b);
    }
}