class Solution {
    public int solution(int n, int k) {
        k = Math.max(0, k - (n / 10));

        return n * 12000 + k * 2000;
    }
}