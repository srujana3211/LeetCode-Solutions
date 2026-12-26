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
        int dp[][] = new int[n+1][2];
        for(int idx = n-1; idx>=0; idx--){
            for(int buy = 1; buy>=0; buy--){
                int take = Integer.MIN_VALUE, nottake = Integer.MIN_VALUE;
                if(buy==1){
                    take = Math.max(-prices[idx]+dp[idx+1][0], dp[idx+1][1]);
                }
                else{
                    nottake = Math.max(-fee+prices[idx]+dp[idx+1][1], dp[idx+1][0]);
                } 
                dp[idx][buy] = Math.max(take, nottake);
            }
        }
        return dp[0][1];
    }
}