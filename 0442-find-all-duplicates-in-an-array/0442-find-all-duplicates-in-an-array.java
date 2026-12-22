class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer>list=new ArrayList<>();
        
        for(int i=0;i<nums.length;i++){
            int ind=nums[i];
            if(ind<0){
                ind*=-1;
            }
            ind-=1;
            if(nums[ind]<0){
                list.add(ind+1);
            }else{
                nums[ind]=nums[ind]*-1;
            }
        }
        return list;
    }
}