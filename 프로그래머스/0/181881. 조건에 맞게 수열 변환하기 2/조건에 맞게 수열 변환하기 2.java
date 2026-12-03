class Solution {
    private int[] copy(int[] arr) {
        int[] ret = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            ret[i] = arr[i];
        }
        
        return ret;
    }
    
    private boolean eq(int[] arr1, int[] arr2) {
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }            
        }
        
        return true;
    }
    
    private int[] op(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            if (num >= 50 && num % 2 == 0) {
                arr[i] = num / 2;
            } else if (num < 50 && num % 2 == 1) {
                arr[i] = num * 2 + 1;
            }
        }
        
        return arr;
    }
    
    
    public int solution(int[] arr) {
        int answer = 0;
        int[] arr1 = copy(arr);
        int[] arr2 = op(copy(arr1));
        
        while (!eq(arr1, arr2)) {
            arr1 = copy(arr2);
            arr2 = op(copy(arr1));
            answer++;
        }
        
        return answer;
    }
}