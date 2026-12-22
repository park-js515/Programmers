import java.util.*;

class Solution {
    private boolean[] isNotPrime = new boolean[10001];

    private void getPrime() {
        for (int i = 2; i <= 100; i++) {
            if (isNotPrime[i]) continue;
            for (int j = i * 2; j <= 10000; j += i) {
                isNotPrime[j] = true;
            }
        }
    }
    
    public int[] solution(int n) {
        getPrime();
        List<Integer> list = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!isNotPrime[i] && n % i == 0) {
                list.add(i);
            } 
        }
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}