class Solution {
    public int minFlips(int[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            int left=0;
            int right=grid[i].length-1;
            while(left<=right){
                if(grid[i][left++]!=grid[i][right--]){
                    count++;
                }
            }
        }
        int count1=0;
        for(int i=0;i<grid[0].length;i++){
            int left=0;
            int right=grid.length-1;
            while(left<=right){
                if(grid[left++][i]!=grid[right--][i]){
                    count1++;
                }
            }
        }
        return Math.min(count,count1);
    }
}