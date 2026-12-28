class Solution {
    public int numberOfSubstrings(String s) {
        int a = -1, b = -1, c= -1;
        int i, n = s.length(), ans = 0;
        for(i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch=='a') a = i;
            if(ch=='b') b = i;
            if(ch=='c') c = i;
            if(a!=-1 && b!=-1 && c!=-1){
                ans += 1+ Math.min(a, Math.min(b, c));
            }
        }
        return ans;
    }
}