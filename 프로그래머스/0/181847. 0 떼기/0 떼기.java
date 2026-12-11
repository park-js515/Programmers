class Solution {
    public String solution(String n_str) {
        int index = 0;
        while (index < n_str.length()) {
            if (n_str.charAt(index) == '0') {
                index++;
            } else {
                break;
            }
        }
        return n_str.substring(index, n_str.length());
    }
}