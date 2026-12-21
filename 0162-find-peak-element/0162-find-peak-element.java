class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int l = 1, h = n-2, mid;
        if(n == 1) return 0;
        while(l<=h){
            mid = l+(h-l)/2;
            if(nums[mid-1]<nums[mid] && nums[mid+1]<nums[mid]){
                return mid;
            }
            else if(mid-1>=0 && nums[mid-1]>nums[mid]){
                h = mid-1;
            }
            else{
                l = mid+1;
            }
        }
        if(nums[0]>nums[1]) return 0;
        return n-1;
    }
}