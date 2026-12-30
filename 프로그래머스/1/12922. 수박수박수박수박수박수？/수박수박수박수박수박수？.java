class Solution {
    public String solution(int n) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("수박");
        boolean isOdd = n % 2 == 1;
        int t = 2;
        
        while (n >= t) {
            if ((n & t) > 0) {
                sb1.append(sb2);
            }
            sb2.append(sb2);
            t <<= 1;
        }
        
        if (isOdd) {
            sb1.append("수");
        }
        
        return sb1.toString();
    }
}