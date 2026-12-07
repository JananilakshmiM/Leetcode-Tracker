// Last updated: 07/12/2026, 12:07:00
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        int n = nums.length;
4        HashSet<Integer> set = new HashSet<>();
5        for(int i=0; i<n; i++) {
6            if(set.contains(nums[i])) {
7                return true;
8            }
9            set.add(nums[i]);
10        }
11        return false;
12    }
13}