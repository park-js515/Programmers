import java.util.*;

class Solution {
    public int solution(int k, int m, int[] score) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : score) {
            pq.add(s);
        }
        
        int cnt = 0;
        int answer = 0;
        while (!pq.isEmpty()) {
            int val = pq.poll();
            cnt++;
            
            if (cnt == m) {
                answer += val * cnt;
                cnt = 0;
            }
        }
        
        return answer;
    }
}