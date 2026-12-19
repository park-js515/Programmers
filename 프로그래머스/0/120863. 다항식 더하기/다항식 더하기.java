class Solution {
    public String solution(String polynomial) {
        String[] splited = polynomial.split(" ");
        int a = 0;
        int b = 0;
        for (String s : splited) {
            if (s.equals("+")) continue;
            if (s.contains("x")) {
                if (s.length() == 1) {
                    a++;
                    continue;
                }
                a += Integer.parseInt(s.substring(0, s.length() - 1));
            } else {
                b += Integer.parseInt(s);
            }
        }
        
        String A = a > 0 ? "" + (a == 1 ? "" : a) + "x" : "";
        String B = b > 0 ? "" + b : "";
        String to = !A.equals("") && !B.equals("") ? " + " : "";
        String answer = A + to + B;
        return !answer.equals("") ? answer : "0";
        
    }
}