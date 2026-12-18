import java.util.*;

class Solution {
    public int[] solution(int n) {
        Set<Integer> set = new HashSet<>();
        for (int i = 1; i < Math.sqrt(n + 1); i++) {
            if (n % i == 0) {
                set.add(i);
                set.add(n / i);
            }
        }
        
        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}