class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        
        long sum = 0;
        long max = 0;

        Map<Integer , Integer> map = new HashMap<>();
        int isDup = 0;

        for(int i = 0; i< k; i++){

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            sum = sum + nums[i];

            if(map.get(nums[i]) == 2){
                isDup++;
            }

        }

        if(isDup==0){
            max = Math.max(max , sum);
        }

        for (int i = k; i<nums.length; i++){
            int numToAdd = nums[i];
            int numToRemove = nums[i-k];

            map.put(numToAdd ,map.getOrDefault(numToAdd ,0) + 1);
            
            if(map.get(numToAdd) == 2){
                isDup++;
            }

            sum = sum + numToAdd;

            if(map.get(numToRemove) == 2){
                isDup--;
            }
            map.put(numToRemove ,map.get(numToRemove) - 1);

            sum = sum - numToRemove;

            if(isDup==0){
            max = Math.max(max , sum);
            }
        }
        return max;
    }
}