class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int arr[]=new int[2];
        int num=0;
        boolean flag=false;
        for(int i=0;i<numbers.length;i++){
            arr[0]=i+1;
            num=target-numbers[i];
            int left=i+1;
            int right=numbers.length-1;
            while(left<=right){
                int mid=left+(right-left)/2;
                if(numbers[mid]==num){
                    arr[1]=mid+1;
                    flag=true;
                    break;
                }
                if(num>numbers[mid]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
            if(flag==true){
                break;
            }
        }
        return arr;
    }
}