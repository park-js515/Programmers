import java.util.*;

class Solution {
    private int pint(String s) {
        return Integer.parseInt(s);
    }
    
    public int solution(String s) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        String[] splited = s.split(" ");
        for (String a : splited) {
            if (a.equals("Z")) {
                dq.pollLast();
            } else {
                dq.add(pint(a));
            }
        }
        
        int answer = 0;
        while(!dq.isEmpty()) {
            answer += dq.poll();
        }
        
        return answer;
    }
}