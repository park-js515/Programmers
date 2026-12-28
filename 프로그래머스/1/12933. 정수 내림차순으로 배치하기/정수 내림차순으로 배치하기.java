import java.util.*;

class Solution {
    public long solution(long n) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        while (n > 0) {
            pq.add(n % 10);
            n /= 10;
        }
        
        long answer = 0;
        while (!pq.isEmpty()) {
            answer *= 10;
            answer += pq.poll();
        }
        
        return answer;
    }
}