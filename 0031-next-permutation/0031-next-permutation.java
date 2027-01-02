class Solution {
    public void swap(int nums[], int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void reverse(int nums[], int i, int j){
        while(i<j){
            swap(nums, i, j);
            i++;
            j--;
        }
        return;
    }
    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n-2;
        while(i>=0 && nums[i]>=nums[i+1]){
            i--;
        }
        int idx = i;
        if(i==-1){
            reverse(nums, 0, n-1);
            return;
        }
        i = n-1;
        while(i>idx){
            if(nums[i]>nums[idx]){
                swap(nums, idx, i);
                break;
            }
            i--;
        }
        reverse(nums, idx+1, n-1);
        return;
    }
}