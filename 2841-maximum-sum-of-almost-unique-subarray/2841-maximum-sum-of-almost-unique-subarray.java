class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long max = 0;

        for (int i = 0; i < k; i++) {
            map.put(nums.get(i), map.getOrDefault(nums.get(i), 0) + 1);
            sum += nums.get(i);
        }

        if (map.size() >= m) {
            max = sum;
        }

        for (int i = k; i < nums.size(); i++) {

            int remove = nums.get(i - k);

            sum -= remove;

            map.put(remove, map.get(remove) - 1);

            if (map.get(remove) == 0) {
                map.remove(remove);
            }

            int add = nums.get(i);

            sum += add;

            map.put(add, map.getOrDefault(add, 0) + 1);

            if (map.size() >= m) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}