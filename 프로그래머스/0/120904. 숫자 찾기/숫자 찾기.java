class Solution {
    public int solution(int num, int k) {
        String st = "" + num;
        return st.indexOf("" + k) != -1 ? st.indexOf("" + k) + 1 : -1;
    }
}