// Last updated: 07/12/2026, 14:14:16
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int n = nums.length;
4        for(int i=0; i<n; i++) {
5            if(nums[i] == target) {
6                return i;
7            }
8            if(nums[i] > target) {
9                return i;
10            }
11        }
12        return n;
13    }
14}