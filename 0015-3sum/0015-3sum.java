class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int i, j, k, n=nums.length;
        int n1, n2;
        List<List<Integer>> ans = new ArrayList<>();
        for(i=0; i<n; i++){
            while(i<n && i!=0 && nums[i]==nums[i-1]){
                i++;
            }
            j = i+1;
            k = n-1;
            while(j<k){
                List<Integer> list = new ArrayList<>();
                if((nums[i]+nums[j]+nums[k])==0){
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ans.add(list);
                    n1 = nums[j]; 
                    n2 = nums[k];
                    while(j<k && nums[j]==n1){
                        j++;
                    }
                    while(j<k &&nums[k]==n2){
                        k--;
                    }
                }
                else if((nums[i]+nums[j]+nums[k])<0){
                    n1 = nums[j]; 
                    while(j<k &&nums[j]==n1){
                        j++;
                    }
                }
                else{
                    n2 = nums[k];
                    while(j<k && nums[k]==n2){
                        k--;
                    }
                }
            }
        }
        return ans;
    }
}