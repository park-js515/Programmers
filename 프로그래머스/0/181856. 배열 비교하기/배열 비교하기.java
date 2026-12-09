class Solution {
    int sum(int[] arr) {
        int ret = 0;
        for (int i : arr) {
            ret += i;
        }
        
        return ret;
    }
    
    public int solution(int[] arr1, int[] arr2) {
        int len1 = arr1.length, len2 = arr2.length;
        if (len1 > len2) return 1;
        if (len1 < len2) return -1;
        int sum1 = sum(arr1), sum2 = sum(arr2);
        if (sum1 > sum2) return 1;
        if (sum1 < sum2) return -1;
        
        return 0;
    }
}