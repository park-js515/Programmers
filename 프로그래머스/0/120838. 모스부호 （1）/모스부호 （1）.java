class Solution {
    private String[] morse = {
        ".-","-...","-.-.","-..",
        ".","..-.","--.","....","..",
        ".---","-.-",".-..","--","-.",
        "---",".--.","--.-",".-.","...",
        "-","..-","...-",".--","-..-",
        "-.--","--.."
        };
    
    public String solution(String letter) {
        StringBuilder sb = new StringBuilder();
        String[] splited = letter.split(" ");
        
        point : for (String st : splited) {
            for (int i = 0; i < 26; i++) {
                if (st.equals(morse[i])) {
                    sb.append((char) (i + 'a'));
                    continue point;
                }
            }
        }
        
        return sb.toString();
    }
}