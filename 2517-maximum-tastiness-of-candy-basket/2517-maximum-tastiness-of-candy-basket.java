class Solution {
    public int maximumTastiness(int[] price, int k) {
        Arrays.sort(price);
        int low=0;
        int high=price[price.length-1]-price[0];

        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(price,mid,k)){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return high;
    }
    private boolean isPossible(int price[], int mid, int k){
        int last=price[0];
        int count=1;
        for(int i=1;i<price.length;i++){
            if(price[i]-last>=mid){
                last=price[i];
                count++;
                if(count>=k){
                    return true;
                }
                
            }
        }
        return false;
    }
}