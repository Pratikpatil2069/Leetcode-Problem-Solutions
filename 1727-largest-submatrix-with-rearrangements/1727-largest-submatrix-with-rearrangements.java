class Solution {
    public int largestSubmatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int arr[] = new int[n];
        int max = 0;

        for(int i = 0; i < m; i++) {

            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == 1) {
                    arr[j]++;
                }
                else {
                    arr[j] = 0;
                }
            }

            int temp[] = arr.clone();
            Arrays.sort(temp);

            int width = 1;

            for(int j = n-1; j >= 0; j--) {
                int area = temp[j] * width;
                max = Math.max(max, area);
                width++;
            }
        }

        return max;
    }
}