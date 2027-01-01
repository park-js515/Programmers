import java.util.*;

class Solution {
    public int solution(int[] ingredient) {
        if (ingredient.length < 4) return 0;
        
        ArrayDeque<Integer> q1 = new ArrayDeque<>();
        ArrayDeque<Integer> q2 = new ArrayDeque<>();
        ArrayList<Integer> pattern = new ArrayList<>(Arrays.asList(1, 2, 3, 1));
        ArrayList<Integer> temp;
        int answer = 0;
        
        for (int i = 0; i < ingredient.length; i++) {
            while (q2.size() < 3 && !q1.isEmpty()) {
                q2.addFirst(q1.pollLast());
            }
            q2.add(ingredient[i]);
            temp = new ArrayList<>(q2);
            if (temp.equals(pattern)) {
                q2.clear();
                answer++;
            } else {
                if (q2.size() == 4) {
                    q1.add(q2.poll());
                }
            }
        }
        
        return answer;
    }
}