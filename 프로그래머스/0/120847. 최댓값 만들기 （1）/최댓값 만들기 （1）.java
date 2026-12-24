import java.util.*;

class Solution {
    public int solution(int[] numbers) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int number : numbers) {
            pq.add(number);
        }
        
        return pq.poll() * pq.poll();
    }
}