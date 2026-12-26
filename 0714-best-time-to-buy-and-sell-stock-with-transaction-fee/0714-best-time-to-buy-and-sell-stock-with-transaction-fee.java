class Solution {
    public int helper(int[] prices, int fee, int idx, int buy, int n, int dp[][]){
        if(idx>=n){
            return 0;
        }
        if(dp[idx][buy]!=-1) return dp[idx][buy];
        int take = Integer.MIN_VALUE, nottake = Integer.MIN_VALUE;
        if(buy==1){
            take = Math.max(-prices[idx]+helper(prices, fee, idx+1, 0, n, dp), helper(prices, fee, idx+1, 1, n, dp));
        }
        else{
            nottake = Math.max(-fee+prices[idx]+helper(prices, fee, idx+1, 1, n, dp), helper(prices, fee, idx+1, 0, n, dp));
        } 
        return dp[idx][buy] = Math.max(take, nottake);
    }
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int dp[][] = new int[n][2];
        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return helper(prices, fee, 0, 1, n, dp);
    }
}