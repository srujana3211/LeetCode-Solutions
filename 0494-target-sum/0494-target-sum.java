class Solution {
    public int helper(int nums[], int target, int idx, int n){
        if(idx >= n){
            if(target==0) return 1;
            return 0;
        }
        int take = 0, nottake =0;
        if(target>=nums[idx]){
            take = helper(nums, target-nums[idx], idx+1, n);
        }
        nottake = helper(nums, target, idx+1, n);
        return take + nottake;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int i, n = nums.length, sum =0;
        for(i=0; i<n; i++){
            sum += nums[i];
        }
        if(sum < Math.abs(target) || Math.abs(sum - target)%2!=0) return 0;
        int t = Math.abs(sum - target)/2;
        int ans = helper(nums, t, 0, n);
        return ans;
    }
}