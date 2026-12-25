class Solution {
    public int sumSubarrayMins(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int i, n = arr.length;
        int nse[] = new int[n];
        int pse[] = new int[n];
        for(i=n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.isEmpty()) nse[i] = n;
            else nse[i] = st.peek();
            st.push(i);
        }
        
        st = new Stack<>();
        for(i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            if(st.isEmpty()) pse[i] = -1;
            else pse[i] = st.peek();
            st.push(i);
        }
        long ans = 0;
        for(i=0; i<n; i++){
            int left = i-pse[i];
            int right = nse[i]-i;
            ans = (ans + (long)left*right*arr[i])% 1000000007;
        }
        return (int)ans;
    }
}