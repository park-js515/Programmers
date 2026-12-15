class Solution {
    private String move(String s) {
        return s.substring(s.length() - 1) + s.substring(0, s.length() - 1);
    }
    
    public int solution(String A, String B) {
        if (A.equals(B)) {
            return 0;
        }
        
        for (int i = 1; i <= B.length(); i++) {
            A = move(A);
            if (A.equals(B)) {
                return i;
            }
        }
        
        return -1;
    }
}