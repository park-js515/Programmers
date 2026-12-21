class Solution {
    public String solution(String my_string) {
        boolean bucket[] = new boolean[200];
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < my_string.length(); i++) {
            char ch = my_string.charAt(i);
            if (!bucket[ch - ' ']) {
                bucket[ch - ' '] = true;
                sb.append(ch);
            }
        }
        
        return sb.toString();
    }
}