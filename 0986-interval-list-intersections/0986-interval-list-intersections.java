class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        ArrayList<int[]> list=new ArrayList<>();
        for(int i=0;i<firstList.length;i++){
            int min=firstList[i][0];
            int max=firstList[i][1];
            int ind=0;
            for(int j=ind;j<secondList.length;j++){
                if(max<secondList[j][0]){
                    break;
                }else if(min>secondList[j][1]){
                    ind=i+1;
                    continue;
                }else{
                    int arr[]=new int[2];
                    arr[0]=Math.max(min,secondList[j][0]);
                    arr[1]=Math.min(max,secondList[j][1]);
                    list.add(arr);
                }
            }
        }
        int ans[][]=new int[list.size()][2];
        for(int i=0;i<list.size();i++){
            int nums[]=list.get(i);
            ans[i][0]=nums[0];
            ans[i][1]=nums[1];
        }
        return ans;
    }
}