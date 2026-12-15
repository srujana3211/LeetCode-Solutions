class Solution {
    public int longestConsecutive(int[] nums) {
        int i, n = nums.length;
        Set<Integer> set = new HashSet<>();
        int ans = 0;
        for(i=0; i<n; i++){
            set.add(nums[i]);
        }
        for (int ele : set) {
            if (set.contains(ele - 1)) continue;

            int count = 0;

            while (set.contains(ele)) {
                count++;
                ele++;
            }

            ans = Math.max(ans, count);
        }
        return ans;
    }
}