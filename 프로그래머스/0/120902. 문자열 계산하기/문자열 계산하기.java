class Solution {
    private int pint(String s) {
        return Integer.parseInt(s);
    }
    
    private int op (int a, String o, String str_b) {
        int b = pint(str_b);
        
        if (o.equals("-")) {
            return a - b;
        }
        
        return a + b;
    }
    
    public int solution(String my_string) {
        String[] splited = my_string.split(" ");
        int answer = pint(splited[0]);
        for (int i = 1; i < splited.length; i+= 2) {
            answer = op(answer, splited[i], splited[i + 1]);
        }
        
        return answer;
    }
}