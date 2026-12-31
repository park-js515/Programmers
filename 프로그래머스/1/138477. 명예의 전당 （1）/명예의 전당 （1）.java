import java.util.*;

class Solution {
    public int[] solution(int k, int[] score) {
        PriorityQueue<Integer> minQ = new PriorityQueue<>();
        int size = 0;
        int[] answer = new int[score.length];
        for (int i = 0; i < score.length; i++) {
            if (size < k) {
                size++;
                minQ.add(score[i]);
            } else {
                if (minQ.peek() < score[i]) {
                    minQ.poll();
                    minQ.add(score[i]);
                }
            }
            
            answer[i] = minQ.peek();
        }
        
        return answer;
    }
}