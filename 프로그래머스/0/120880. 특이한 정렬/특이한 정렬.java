import java.util.*;

class Solution {
    public int[] solution(int[] numlist, int n) {
        List<Integer> list = new ArrayList<>();
        for (int i : numlist) {
            list.add(i);
        }
        Collections.sort(list, (o1, o2) -> {
            int v1 = Math.abs(o1 - n);
            int v2 = Math.abs(o2 - n);
            
            if (v1 != v2) {
                return Integer.compare(v1, v2);
            }
            
            return Integer.compare(o2, o1);
        });
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}