class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans =0, i, n = nums.length, sum =0;
        for(i=0; i<n; i++){
            sum += nums[i];
            if(map.containsKey(sum-goal)){
                ans += map.get(sum-goal);
            }
            map.put(sum, map.getOrDefault(sum, 0)+1);
        }
        return ans;
    }
}