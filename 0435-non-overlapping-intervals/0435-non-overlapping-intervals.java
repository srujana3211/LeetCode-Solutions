class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b)->{
            if(a[1]==b[1]){
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        int i, n = intervals.length, last = intervals[0][1], ans =0;
        List<int[]> list = new ArrayList<>();
        for(i=0; i<n; i++){
            list.add(intervals[i]);
            System.out.println(intervals[i][0]+"      "+intervals[i][1]);
            System.out.println();
        }
        for(i=1; i<list.size();){
           if(last>list.get(i)[0]){
                list.remove(i);
                ans++;
           }
           else{
                last = list.get(i)[1];
                i++;
           }
        }
        return ans;
    }
}