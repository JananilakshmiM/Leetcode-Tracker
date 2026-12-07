// Last updated: 07/12/2026, 11:20:05
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int n = nums.length;
4        int sum=0;
5        int[] res = new int[n];
6        for(int i=0; i<n; i++) {
7            sum += nums[i];
8            res[i] = sum;
9        }
10        return res;
11    }
12}