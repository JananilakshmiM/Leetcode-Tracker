// Last updated: 29/12/2026, 09:31:54
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n = nums.length;
4        int left = 0;
5        int right = 1;
6        while(right < n) {
7            if(nums[left] == nums[right]) {
8                right++;
9            }
10            else {
11                left++;
12                nums[left] = nums[right];
13            }
14        }
15        return left + 1;
16    }
17}