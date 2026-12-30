class Solution {
    public int countCompleteSubarrays(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int ind = 0;
        boolean found = false;
        for (int j = 0; j < nums.length; j++) {
            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            if (map.size() == set.size()) {
                ind = j;
                count += nums.length - j;
                found = true;
                break;
            }
        }
        if (!found) {
            return 0;
        }

        for (int i = 1; i < nums.length; i++) {
            if (map.get(nums[i - 1]) == 1) {
                map.remove(nums[i - 1]);
            } else {
                map.put(nums[i - 1], map.get(nums[i - 1]) - 1);
            }

            if (map.size() == set.size()) {
                count += nums.length - ind;
            } else {
                found = false;
                for (int j = ind + 1; j < nums.length; j++) {
                    map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
                    if (map.size() == set.size()) {
                        count += nums.length - j;
                        ind = j;
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    break;
                }
            }
        }

        return count;
    }
}