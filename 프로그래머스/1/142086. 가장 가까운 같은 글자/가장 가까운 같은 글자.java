class Solution {
    private int getIndex(char ch) {
        return ch - 'a';
    }
    
    public int[] solution(String s) {
        int[] bucket = new int[26];
        for (int i = 0; i < 26; i++) {
            bucket[i] = -1;
        }
        
        int[] answer = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            int index = getIndex(s.charAt(i));
            if (bucket[index] == -1) {
                answer[i] = -1;
            } else {
                answer[i] = i - bucket[index];
            }
            bucket[index] = i;
        }
        
        return answer;
    }
}