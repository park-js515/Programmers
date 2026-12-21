class Solution {
    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        
        return gcd(b, a % b);
    }
    
    public int solution(int a, int b) {
        int gcd = gcd(a, b);
        b /= gcd;
        
        while (b % 5 == 0) {
            b /= 5;
            if (b == 0) break;
        }
        while (b % 2 == 0) {
            b /= 2;
            if (b == 0) break;
        }

        return b == 1 ? 1 : 2;
    }
}