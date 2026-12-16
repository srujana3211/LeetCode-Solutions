class Solution {
    public int helper(int nums[], int idx, int t, int n, int dp[][]){
        if(idx == n) return 0;
        if(dp[idx][t]!=-1) return dp[idx][t];
        int take = Integer.MIN_VALUE;
        if(t==1){
            take = nums[idx] + helper(nums, idx+1, 0, n, dp);
        }
        int nottake = helper(nums, idx+1, 1, n, dp);
        return dp[idx][t] = Math.max(take, nottake);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n][2];
        for(int i=0; i<n; i++) Arrays.fill(dp[i], -1);
        return helper(nums, 0, 1, n, dp);
    }
}