class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int i, n = nums.length;
        int e1 = Integer.MIN_VALUE, c1 = 0, e2 = Integer.MIN_VALUE, c2 = 0;
        for(i=0; i<n; i++){
            if(c1 ==0 && nums[i]!=e2){
                e1 = nums[i];
                c1 = 1;
            }
            else if(c2 ==0 && nums[i]!=e1){
                e2 = nums[i];
                c2 = 1;
            }
            else if(nums[i]==e1) c1++;
            else if(nums[i]==e2) c2++;
            else{
                c1--;
                c2--;
            }
        }
        c1 =0;
        c2 = 0;
        List<Integer> ans = new ArrayList<>();
        for(i=0; i<n; i++){
            if(e1==nums[i]) c1++;
            if(e2==nums[i]) c2++;
        }
        if(c1>(n/3)) ans.add(e1);
        if(c2>(n/3)) ans.add(e2);
        return ans;
    }
}