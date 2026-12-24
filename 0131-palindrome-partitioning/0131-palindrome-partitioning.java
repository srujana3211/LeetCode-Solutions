class Solution {
    public boolean ispali(String s){
        int i=0, j, n = s.length();
        j = n-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public void helper(String s, int idx, List<String> list, List<List<String>> ans, int n){
        if(idx==n){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=idx; i<n; i++){
            if(ispali(s.substring(idx, i+1))){
                list.add(s.substring(idx, i+1));
                helper(s, i+1, list, ans, n);
                list.remove(list.size()-1);
            }
        }
        return;
    }
    public List<List<String>> partition(String s) {
        List<String> list = new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        int n = s.length();
        helper(s, 0, list, ans, n);
        return ans;
    }
}