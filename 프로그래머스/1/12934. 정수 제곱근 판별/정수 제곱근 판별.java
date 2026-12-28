class Solution {
    public long solution(long n) {
        long q = (long) Math.sqrt(n);
        if ((long) (Math.pow(q, 2)) == n) {
            return (long) (Math.pow(q + 1, 2));
        }
    
        return -1;
    }
}