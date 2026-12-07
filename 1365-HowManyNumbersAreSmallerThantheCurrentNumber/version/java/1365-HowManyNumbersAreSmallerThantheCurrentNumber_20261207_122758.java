// Last updated: 07/12/2026, 12:27:58
1class Solution {
2    public int[] smallerNumbersThanCurrent(int[] nums) {
3        int n = nums.length;
4        int[] ans = new int[n];
5        for(int i=0; i<n; i++) {
6            int count = 0;
7            for(int j=0; j<n; j++) {
8                if(j != i && nums[j] < nums[i]) {
9                    count++;
10                }
11            }
12            ans[i] = count;
13        }
14        return ans;
15    }
16}