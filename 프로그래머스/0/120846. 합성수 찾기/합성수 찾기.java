class Solution {
    private boolean[] getPrime(int n) {
        boolean[] isNotPrime = new boolean[n + 1];
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (isNotPrime[i]) continue;
            for (int j = i * 2; j <= n; j += i) {
                isNotPrime[j] = true;
            }
        }
        
        return isNotPrime;
    }
    
    public int solution(int n) {
        boolean[] isNotPrime = getPrime(n);
        int answer = 0;
        for (int i = 2; i <= n; i++) {
            if (isNotPrime[i]) answer++;
        }
        
        return answer;
    }
}