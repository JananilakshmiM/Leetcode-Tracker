// Last updated: 29/12/2026, 18:22:01
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int n = nums.length;
4        int count=0;
5        int max=0;
6        for(int i=0; i<n; i++) {
7            if(nums[i]==1) {
8                count++;
9                max=Math.max(max,count);
10            }
11            else {
12                count = 0;
13            }
14        }
15        return max; 
16    }
17}