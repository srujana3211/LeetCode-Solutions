class Solution {
    public int helper(int nums[], int goal){
        int i =0, n = nums.length, j = 0;
        int sum = 0, ans =0;
        while(i<n){
            sum += nums[i];
            while(j<=i && sum>goal){
                sum-= nums[j];
                j++;
            }
            ans += i-j+1;
            i++;
        }
        return ans;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return helper(nums, goal)-helper(nums, goal-1);
    }
}