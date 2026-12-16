class Solution {
    public boolean helper(int[] piles, int h, long mid){
        long ch = 0;
        int i, n = piles.length;
        for(i=0; i<n; i++){
            ch += Math.ceil((double)piles[i]/(double)mid);
        }
        return ch<=h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length, i;
        long max =0;
        for(i=0; i<n; i++){
            max = Math.max(max, piles[i]);
        }
        long low = 1, high = max;
        long ans = high, mid;
        while(low<=high){
            mid = low+(high-low)/2;
            if(helper(piles, h, mid)){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return (int)ans;
    }
}