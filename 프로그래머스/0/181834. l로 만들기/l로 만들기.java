class Solution {
    public String solution(String myString) {
        StringBuilder sb = new StringBuilder(myString);
        for (int i = 0; i < myString.length(); i++) {
            char ch = myString.charAt(i);
            if (ch < 'l') {
                sb.replace(i, i + 1, "l");
            }
        }
        return sb.toString();
    }
}