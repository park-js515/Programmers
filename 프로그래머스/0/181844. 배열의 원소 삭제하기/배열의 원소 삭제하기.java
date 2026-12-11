import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        List<Integer> list = new ArrayList<>();
        
        point : for (int a : arr) {
            for (int b : delete_list) {
                if (a == b) {
                    continue point;
                }
            }
            list.add(a);
        }
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}