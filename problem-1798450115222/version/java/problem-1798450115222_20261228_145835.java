// Last updated: 28/12/2026, 14:58:35
1class Solution {
2    public int maxProduct(int[] nums) {
3        int n = nums.length;
4        int res = 0;
5        for(int i = 0; i < n; i++) {
6            for(int j = i + 1; j < n; j++) {
7                    res = Math.max(res, (nums[i] - 1) * (nums[j] -1));
8            }
9        }
10        return res;
11    }
12}