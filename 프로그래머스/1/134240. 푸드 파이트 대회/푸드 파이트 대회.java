class Solution {
    public String solution(int[] food) {
        StringBuilder sb1 = new StringBuilder();
        for (int i = 1; i < food.length; i++) {
            String s = Integer.toString(i);
            for (int j = 0; j < food[i] / 2; j++) {
                sb1.append(s);
            }
        }
        
        StringBuilder sb2 = new StringBuilder(sb1);
        sb1.append("0");
        sb1.append(sb2.reverse());
        
        return sb1.toString();
    }
}