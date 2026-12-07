import java.util.*;

class Solution {
    public int[] solution(String myString) {
        List<Integer> list = new ArrayList<>();
        int cnt = 0;
        for (int i = 0; i < myString.length(); i++) {
            if (myString.charAt(i) != 'x') {
                cnt++;
            } else {
                list.add(cnt);
                cnt = 0;
            }
        }
        list.add(cnt);
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}