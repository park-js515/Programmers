class Solution {
    public int solution(int[][] sizes) {
        for (int i = 0; i < sizes.length; i++) {
            int[] size = sizes[i];
            if (size[0] < size[1]) {
                int temp = size[0];
                size[0] = size[1];
                size[1] = temp;
            }
        }
        
        int a = 0;
        int b = 0;
        for (int[] size : sizes) {
            a = Math.max(a, size[0]);
            b = Math.max(b, size[1]);
        }
        
        return a * b;
    }
}