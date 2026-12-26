class Solution {
    public int singleNonDuplicate(int[] nums) {
        int xor = 0, i, n = nums.length;
        for(i=0; i<n; i++){
            xor ^= nums[i];
        }
        return xor;
    }
}