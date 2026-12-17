class Solution {
    private int pint(String s) {
        return Integer.parseInt(s);    
    }
    
    private String op(String st) {
        String[] splited = st.split(" ");
        int a = pint(splited[0]);
        int b = pint(splited[2]);
        int c = pint(splited[4]);
        
        if (splited[1].equals("-")) {
            return a - b == c ? "O" : "X";
        }
        return a + b == c ? "O" : "X";
    } 
    
    public String[] solution(String[] quiz) {
        String[] answer = new String[quiz.length];
        for (int i = 0; i < quiz.length; i++) {
            answer[i] = op(quiz[i]);
        }
        
        return answer;
    }
}