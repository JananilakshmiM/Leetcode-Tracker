// Last updated: 07/12/2026, 11:38:17
1class Solution {
2    public int maximumWealth(int[][] accounts) {
3        int m = accounts.length;
4        int n = accounts[0].length;
5        int max=0;
6        for(int i=0; i<m; i++) {
7            int a = 0;
8            for(int j=0; j<n; j++) {
9                a += accounts[i][j];
10            }
11            max=Math.max(max, a);
12        }
13        return max;
14    }
15}