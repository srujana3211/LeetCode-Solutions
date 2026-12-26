class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length, l=1, h=n-2, mid;
        if(n==1) return nums[0];
        while(l<=h){
            mid = l+(h-l)/2;
            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1]) return nums[mid];
            else if(mid%2==0){
                if(nums[mid]==nums[mid+1]){
                    l = mid+1;
                }
                else{
                    h = mid-1;
                }
            }
            else{
                if(nums[mid]==nums[mid-1]){
                    l = mid+1;
                }
                else{
                    h = mid-1;
                }
            }
        }
        if(nums[0]!=nums[1]) return nums[0];
        return nums[n-1];
    }
}