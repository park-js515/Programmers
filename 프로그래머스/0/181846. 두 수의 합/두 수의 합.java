class Solution {
    public String solution(String a, String b) {
        int p1 = a.length() - 1;
        int p2 = b.length() - 1;
        int v1, v2;
        int val = 0;
        int c = 0;
        StringBuilder sb = new StringBuilder();
        
        while (p1 >= 0 || p2 >= 0) {
            if (p1 < 0) {
                v1 = 0;
            } else {
                v1 = a.charAt(p1) - '0';
            }
            if (p2 < 0) {
                v2 = 0;
            } else {
                v2 = b.charAt(p2) - '0';
            }
            
            val = v1 + v2 + c;
            c = val / 10;
            val %= 10;
            sb.insert(0, "" + val);
            
            p1--;
            p2--;
        }
        
        if (c != 0) {
            sb.insert(0, "" + c);
        }
        
        return sb.toString();
    }
}