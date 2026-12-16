class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int i, n = intervals.length;
        int last, start = newInterval[0]; 
        List<int[]> list = new ArrayList<>();
        for(i=0; i<n; i++){
            last = intervals[i][1];
            if(last>=newInterval[0]){
                start = Math.min(newInterval[0], intervals[i][0]);
                break;
            }
            list.add(intervals[i]);
        }
        if(i==n){
            list.add(newInterval); 
        }
        else{
            last = newInterval[1];
            while(i<n && intervals[i][0] <= newInterval[1]){
                last = Math.max(last, intervals[i][1]);
                i++;
            }
            list.add(new int[] {start, last});
        }
        while(i<n){
            list.add(intervals[i]);
            i++;
        }
        int ans[][] = new int[list.size()][2];
        for(i=0; i<list.size(); i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}