
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 1) {
                list.add(i);
            }
        }

        int count = 0;
        int pre = -1;

        for (int i = 0; i <= list.size() - k; i++) {

            int f = list.get(i);
            int l = list.get(i + k - 1);

            int num1 = f - pre;
            int num2;

            if (i + k < list.size()) {
                num2 = list.get(i + k) - l;
            } else {
                num2 = nums.length - l;
            }

            count += num1 * num2;

            pre = f;
        }

        return count;
    }
}
