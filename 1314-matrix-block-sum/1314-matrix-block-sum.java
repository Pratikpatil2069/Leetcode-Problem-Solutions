class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m=mat.length;
        int n=mat[0].length;
        int preSum[][]=new int[m][n];
        for(int i=0;i<m;i++){
            int sum=0;
            for(int j=0;j<n;j++){
                sum+=mat[i][j];
                preSum[i][j]=sum;
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int sum=0;
                int start=Math.max(0,j-k)-1;
                int end=Math.min(n-1,j+k);
                for(int r=Math.max(0,i-k);r<=Math.min(m-1,i+k);r++){
                    if(start>=0 && start<n){
                        sum+=preSum[r][end]-preSum[r][start];
                    }else{
                        sum+=preSum[r][end];
                    }
                }
                mat[i][j]=sum;
            }
        }
        return mat;
    }
}