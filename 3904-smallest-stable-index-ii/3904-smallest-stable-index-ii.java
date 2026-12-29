class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int max[]=new int[n];
        int min[]=new int[n];
        int l=Integer.MIN_VALUE;
        int s=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(l<nums[i]){
                l=nums[i];
                max[i]=l;
            }else{
                max[i]=l;
            }
            if(s>nums[nums.length-1-i]){
                s=nums[nums.length-1-i];
                min[nums.length-1-i]=s;
            }else{
                min[nums.length-1-i]=s;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(max[i]-min[i]<=k){
                return i;
            }
        }
        return -1;
    }
}