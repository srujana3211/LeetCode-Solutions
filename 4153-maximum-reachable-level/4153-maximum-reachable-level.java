class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int ans = x;
        int diff = 70-x;
        if(diff>0){
            if(diff*fastRate <= t){
                t -= diff*fastRate;
                ans = 70;
            }
            else{
                return ans+(t/fastRate);
            }
        }
        ans += t/slowRate;
        return ans>100? 100: ans;
    }
}