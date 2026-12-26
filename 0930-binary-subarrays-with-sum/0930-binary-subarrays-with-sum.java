class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int i =0, n = nums.length, j = 0;
        int sum = 0, ans =0;
        int temp =0, ts =0;
        while(i<n){
            sum += nums[i];
            while(sum>goal){
                sum-= nums[j];
                j++;
            }
            temp = j;
            ts = sum;
            while(temp<=i && ts==goal){
                ans++;
                ts -= nums[temp];
                temp++;
            }
            i++;
        }
        return ans;
    }
}