class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b)->{
            if(a[1]==b[1]){
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        int i, n = intervals.length, last = intervals[0][1], ans =1;
        for(i=1; i<n; i++){
           if(last<=intervals[i][0]){
                last = intervals[i][1];
                ans++;
           }
        }
        return n-ans;
    }
}