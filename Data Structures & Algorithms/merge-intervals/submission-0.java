class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();

        merged.add(intervals[0]);

        for(int i = 1; i < intervals.length; i++){
            int[] lastMerged = merged.get(merged.size() - 1);
            int currStart = intervals[i][0];
            int currEnd = intervals[i][1];

            if(currStart <= lastMerged[1]){
                lastMerged[1] = Math.max(currEnd, lastMerged[1]);
            }else {
                merged.add(new int[]{currStart, currEnd});
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}
