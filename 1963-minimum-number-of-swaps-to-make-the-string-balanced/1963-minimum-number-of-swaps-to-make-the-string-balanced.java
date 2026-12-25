class Solution {
    public int minSwaps(String s) {
        int count=0;
        int swapCount=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='['){
                count++;
            }else{
                if(count==0){
                    swapCount++;
                    count++;
                }else{
                    count--;
                } 
            }
        }
        return swapCount;
    }
}