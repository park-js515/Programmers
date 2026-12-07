class Solution {
    public int solution(String myString, String pat) {
        StringBuilder sb = new StringBuilder(myString);
        for (int i = 0; i < myString.length(); i++) {
            if (myString.charAt(i) == 'A') {
                sb.replace(i, i + 1, "B");
            } else {
                sb.replace(i, i + 1, "A");
            }
        }
        
        myString = sb.toString();
        
        return myString.indexOf(pat) != -1 ? 1 : 0;
    }
}