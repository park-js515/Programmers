import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        Deque<Integer> deque = new ArrayDeque<>();
        int i = 0;
        while (i < arr.length) {
            if (deque.isEmpty()) {
                deque.add(arr[i++]);
                continue;
            }
            
            if (deque.peekLast() == arr[i]) {
                deque.pollLast();
                i++;
            } else {
                deque.add(arr[i++]);
            }
        }
        
        return !deque.isEmpty() ? deque.stream().mapToInt(Integer::intValue).toArray() : new int[] {-1};
    }
}