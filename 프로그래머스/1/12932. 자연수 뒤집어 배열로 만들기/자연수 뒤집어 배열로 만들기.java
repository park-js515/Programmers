class Solution {
    public int[] solution(long n) {
        String st = Long.toString(n);
        StringBuilder sb = new StringBuilder(st);
        sb.reverse();
        int[] answer = new int[sb.length()];
        
        for (int i = 0; i < sb.length(); i++) {
            answer[i] = sb.charAt(i) - '0';
        }
        return answer;
    }
}