class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();
        int i, n = num.length();
        if(n<=k) return "0";
        for(i=0; i<n; i++){
            int ele = num.charAt(i)-'0';
            while(k>0 && !st.isEmpty() && st.peek()>ele){
                st.pop();
                k--;
            }
            st.push(ele);
        }
        while(k>0){
            st.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        String s = sb.reverse().toString();
        i=0; 
        while(i<s.length() && s.charAt(i)=='0'){
            i++;
        }
        if(i==s.length() || s.length()==0) return "0";
        return s.substring(i);
    }
}