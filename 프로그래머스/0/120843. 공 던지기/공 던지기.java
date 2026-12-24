class Solution {
    public int solution(int[] numbers, int k) {
        int len = numbers.length;
        return numbers[((k - 1) * 2) % len];
    }
}