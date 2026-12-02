class Solution {
    public String[] solution(String[] names) {
        int len = names.length;
        int n = (len / 5) + (len % 5 > 0 ? 1 : 0);
        String[] answer = new String[n];
        
        int idx = 0;
        for (int i = 0; i < len; i += 5) {
            answer[idx++] = names[i];
        }
        
        return answer;
    }
}