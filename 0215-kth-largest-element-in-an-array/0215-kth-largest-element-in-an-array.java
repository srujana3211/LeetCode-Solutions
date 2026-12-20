class Solution {
    public void swap(int[] nums,int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
        return;
    }
    public int partition(int nums[], int l, int h){
        int i = l+1, j = h;
        int pivot = nums[l];
        while(i<=j){
            while(i<=h && nums[i]>=pivot){
                i++;
            }
            while(j>=l+1 && nums[j]<pivot){
                j--;
            }
            if(i<j) swap(nums, i, j);
        }
        swap(nums, j, l);
        return j;
    }
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int l = 0, h = n-1, pidx = 0;
        while(true){
            pidx = partition(nums, l, h);
            if(pidx==(k-1)) break;
            else if(pidx<(k-1)) l = pidx+1;
            else h = pidx-1;
        }
        return nums[pidx];
    }
}