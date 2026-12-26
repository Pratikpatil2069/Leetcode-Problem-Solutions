class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        ArrayList<int[]> list=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<firstList.length && j<secondList.length){
            int min=firstList[i][0];
            int max=firstList[i][1];
            int min1=secondList[j][0];
            int max1=secondList[j][1];
            int start=Math.max(min,min1);
            int end=Math.min(max,max1);
            
            if(start<=end){
                list.add(new int[]{start,end});
            }

            if(max<max1){
                i++;
            }else{
                j++;
            }
        }
        int ans[][]=new int[list.size()][2];
        for(int l=0;l<list.size();l++){
            int nums[]=list.get(l);
            ans[l][0]=nums[0];
            ans[l][1]=nums[1];
        }
        return ans;
    }
}