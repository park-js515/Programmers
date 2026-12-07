class Solution {
    private int pint(String s) {
        return Integer.parseInt(s);
    }
    
    private int calc(int a, int b, String op) {
        if (op.equals("+")) {
            return a + b;
        }
        if (op.equals("-")) {
            return a - b;
        }
        
        return a * b;
    }
    
    public int solution(String binomial) {
        String[] splited = binomial.split(" ");
        int a = pint(splited[0]), b = pint(splited[2]);
        return calc(a, b, splited[1]);
    }
}