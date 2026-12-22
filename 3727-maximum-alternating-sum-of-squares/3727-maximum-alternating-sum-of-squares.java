class Solution {
    public long maxAlternatingSum(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        Arrays.sort(nums);
        int n=nums.length/2;
        
        long score=nums[n];
        for(int i=n-1;i>=0;i--){
            score-=nums[i];
        }
        
        for(int i=n+1;i<nums.length;i++){
            score+=nums[i];
        }
        return score;
    }
}