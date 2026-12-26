class Solution {
    public int singleNumber(int[] nums) {
        int ans =0, i, j, n = nums.length;
        for(i=0; i<32; i++){
            int sum =0;
            for(j=0; j<n; j++){
                if((nums[j]&(1<<i))!=0){
                    sum++;
                }
            }
            if(sum%3!=0) ans |= (1<<i);
        }
        return ans;
    }
}