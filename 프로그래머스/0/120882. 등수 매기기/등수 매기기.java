import java.util.*;

class Solution {
    public int[] solution(int[][] score) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (int i = 0; i < score.length; i++) {
            pq.add(new Node(score[i], i));
        }
        
        int[] answer = new int[score.length];
        int idx = 1;
        int c = 1;
        int before = -1;
        while (!pq.isEmpty()) {
            Node node = pq.poll();
            if (node.s != before) {
                before = node.s;
                idx = c;
            }
            
            answer[node.index] = idx;
            c++;
        }
        
        return answer;
    }
    
    private class Node implements Comparable<Node> {
        int s;
        int index;
        
        public Node(int[] sc, int i) {
            this.s = sc[0] + sc[1];
            this.index = i;
        }
        
        @Override
        public int compareTo(Node o) {
            return Integer.compare(o.s, this.s);
        }
    }
}