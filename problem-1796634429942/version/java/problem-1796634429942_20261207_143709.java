// Last updated: 07/12/2026, 14:37:09
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n=nums.length;
4        int k=1;
5        for(int i=1; i<n; i++) {
6            if(nums[i] != nums[i-1]) {
7                nums[k] = nums[i]; k++;
8            }
9        }
10        return k;
11        
12    }
13}