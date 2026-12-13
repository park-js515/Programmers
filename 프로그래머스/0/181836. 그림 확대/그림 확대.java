class Solution {
    public String[] solution(String[] picture, int k) {
        int n = picture.length;
        int m = picture[0].length();
        
        String[] answer = new String[n * k];
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < m; j++) {
                for (int a = 0; a < k; a++) {
                    sb.append(picture[i].charAt(j));
                }
            }
            
            String st = sb.toString();
            for (int a = 0; a < k; a++) {
                answer[i * k + a] = new String(st);
            }
        }
        return answer;
    }
}