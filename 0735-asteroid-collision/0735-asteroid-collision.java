class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int i, n = nums.length;
        for(i=0; i<n; i++){
            if(nums[i]>0){
                st.push(nums[i]);
            }
            else{
                while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(nums[i])){
                    st.pop();
                }
                if(!st.isEmpty() && st.peek()==Math.abs(nums[i])){
                    st.pop();
                }
                else if(st.isEmpty() || st.peek()<0){
                    st.push(nums[i]);
                }
            }
        }
        int ans[] = new int[st.size()];
        for(i=0; i<ans.length; i++){
            ans[ans.length-i-1] = st.pop();
        }
        return ans;
    }
}