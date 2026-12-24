class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int arr[]=new int[2];
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            map.put(numbers[i],i);
        }
        for(int i=0;i<numbers.length;i++){
           int num=target-numbers[i];
           if(map.containsKey(num) && map.get(num)!=i){
                arr[0]=Math.min(map.get(num),i)+1;
                arr[1]=Math.max(map.get(num),i)+1;
           }
        }
        return arr;
    }
}