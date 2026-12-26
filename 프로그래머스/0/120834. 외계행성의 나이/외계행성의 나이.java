class Solution {
    public String solution(int age) {
        StringBuilder sb = new StringBuilder();
        while (age > 0) {
            int t = age % 10;
            sb.insert(0, (char) (t + 'a'));
            age /= 10;
        }
        return sb.toString();
    }
}