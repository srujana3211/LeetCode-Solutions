class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length, i = 0, j=n-1;
        long left = 1, right = 1;
        long ans = Integer.MIN_VALUE;
        while(i<n){
            if(left==0) left = 1;
            if(right==0) right = 1;
            left *= nums[i];
            right *= nums[j];
            ans = Math.max(ans, left);
            ans = Math.max(ans, right);
            i++;
            j--;
        }
        return (int)ans;
    }
}