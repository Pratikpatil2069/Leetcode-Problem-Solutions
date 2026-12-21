
class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {

        int m = grid.length - k + 1;
        int n = grid[0].length - k + 1;

        int ans[][] = new int[m][n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                int arr[] = new int[k*k];
                int ind = 0;

                for(int x = i; x < i+k; x++) {
                    for(int y = j; y < j+k; y++) {
                        arr[ind++] = grid[x][y];
                    }
                }

                int min = Integer.MAX_VALUE;

                for(int x = 0; x < arr.length; x++) {
                    for(int y = x+1; y < arr.length; y++) {

                        if(arr[x] != arr[y]) {
                            min = Math.min(min,
                                Math.abs(arr[x] - arr[y]));
                        }
                    }
                }

                if(min == Integer.MAX_VALUE) {
                    min = 0;
                }

                ans[i][j] = min;
            }
        }

        return ans;
    }
}
