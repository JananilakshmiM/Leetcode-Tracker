// Last updated: 29/12/2026, 13:43:24
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n = nums.length;
4        int left = 0;
5        int right = 0;
6        while(right < n) {
7            if(nums[right] == val) {
8                right++;
9            }
10            else {
11                nums[left] = nums[right];
12                left++;
13                right++;
14            }
15        }
16        return left;  
17    }
18}