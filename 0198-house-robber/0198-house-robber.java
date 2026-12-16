class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n+1][2];
        for(int idx = n-1; idx>=0; idx--){
            for(int t = 0; t<2; t++){
                int take = Integer.MIN_VALUE;
                if(t==1){
                    take = nums[idx] + dp[idx+1][0];
                }
                int nottake = dp[idx+1][1];
                dp[idx][t] = Math.max(take, nottake);
            }
        }
        return dp[0][1];
    }
}