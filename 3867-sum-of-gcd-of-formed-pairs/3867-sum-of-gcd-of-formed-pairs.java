class Solution {
    public long gcdSum(int[] nums) {
        int max=0;
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            arr[i]=gcd(max,nums[i]);
        }
        Arrays.sort(arr);
        long sum=0;
        for(int i=0;i<arr.length/2;i++){
            sum+=gcd(arr[i],arr[nums.length-1-i]);
        }
        return sum;
    }
    private int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}