// Last updated: 29/12/2026, 19:50:26
1class Solution {
2    public int[][] merge(int[][] intervals) {
3
4        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
5
6        int[][] result = new int[intervals.length][2];
7        int count = 0;
8
9        for (int i = 0; i < intervals.length; i++) {
10
11            if (count == 0 || result[count-1][1] < intervals[i][0]) {
12                result[count++] = intervals[i];
13            } else {
14                result[count-1][1] =
15                    Math.max(result[count-1][1], intervals[i][1]);
16            }
17        }
18
19        return Arrays.copyOf(result, count);
20    }
21}