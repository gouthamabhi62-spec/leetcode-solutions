class Solution {
    public void duplicateZeros(int[] arr) {
        int n = arr.length;
        int zeros = 0;
        
        for (int i = 0; i + zeros < n; i++) {
            if (arr[i] == 0) {
                if (i + zeros == n - 1) {
                    arr[n - 1] = 0;
                    int j = n - 2;
                    for (i--; i >= 0; i--) {
                        if (arr[i] == 0) {
                            arr[j--] = 0;
                            arr[j--] = 0;
                        } else {
                            arr[j--] = arr[i];
                        }
                    }
                    return;
                }
                zeros++;
            }
        }
        
        int i = n - zeros - 1;
        for (int j = n - 1; i >= 0; i--) {
            if (arr[i] == 0) {
                arr[j--] = 0;
                arr[j--] = 0;
            } else {
                arr[j--] = arr[i];
            }
        }
    }
}