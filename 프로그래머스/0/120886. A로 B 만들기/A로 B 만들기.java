class Solution {
    public int solution(String before, String after) {        
        int[] bucket = new int[26];
        int len = before.length();
        
        for (int i = 0; i < len; i++) {
            char ch1 = before.charAt(i);
            char ch2 = after.charAt(i);
            bucket[ch1 - 'a']++;
            bucket[ch2 - 'a']--;        
        }
        
        int answer = 1;
        for (int i = 0; i < 26; i++) {
            if (bucket[i] != 0) {
                answer = 0;
                break;
            }
        }
        
        return answer;
    }
}