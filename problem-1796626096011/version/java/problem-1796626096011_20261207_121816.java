// Last updated: 07/12/2026, 12:18:16
1class Solution {
2    public int xorOperation(int n, int start) {
3        int[] nums = new int[n];
4        n = nums.length;
5        int sum = 0;
6        for(int i=0; i<n; i++) {
7            nums[i] = start + 2 * i;
8            sum ^= nums[i];
9        }
10        return sum;
11    }
12}