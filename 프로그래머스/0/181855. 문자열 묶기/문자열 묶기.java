class Solution {
    public int solution(String[] strArr) {
        int[] bucket = new int[31];
        for (String str : strArr) {
            bucket[str.length()]++;
        }
        
        int answer = 0;
        for (int i : bucket) {
            answer = Math.max(answer, i);
        }
        
        return answer;
    }
}