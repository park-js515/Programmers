import java.util.*;

class Solution {
    public int[] solution(int k, int[] score) {
        PriorityQueue<Integer> minQ = new PriorityQueue<>();
        int[] answer = new int[score.length];
        
        for (int i = 0; i < score.length; i++) {
            minQ.add(score[i]);
            while (minQ.size() > k) {
                minQ.poll();
            }
            
            answer[i] = minQ.peek();
        }
        
        return answer;
    }
}