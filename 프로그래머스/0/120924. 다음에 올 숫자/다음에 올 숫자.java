class Solution {
    public int solution(int[] common) {
        int gap1 = common[1] - common[0];
        int gap2 = common[2] - common[1];
        
        int answer = 0;
        if (gap1 == gap2) {
            answer = common[common.length - 1] + gap1;
        } else {
            answer = common[common.length - 1] * (gap2 / gap1);
        }
        
        
        return answer;
    }
}