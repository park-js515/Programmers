class Solution {
    public String solution(String s) {
        int[] bucket = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            bucket[ch - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (bucket[i] == 1) {
                sb.append((char) (i + 'a'));
            }
        }
        
        return sb.toString();
    }
}