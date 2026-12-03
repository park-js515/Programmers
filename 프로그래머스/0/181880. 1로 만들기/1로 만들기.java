class Solution {
    private int op(int a) {
        int ret = 0;
        while (a != 1) {
            if (a % 2 == 0) {
                a /= 2;
            } else {
                a = (a - 1) / 2;
            }
            ret++;
        }
        
        return ret;
    }
    
    public int solution(int[] num_list) {
        int answer = 0;
        for (int num : num_list) {
            answer += op(num);
        }
        
        return answer;
    }
}