// Last updated: 07/12/2026, 14:51:10
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int n=nums.length;
4        int k = 0;
5        for(int i=0; i<n; i++) {
6            if(nums[i] != 0) {
7                int temp=nums[i];
8                nums[i] = nums[k];
9                nums[k]=temp;
10                k++;
11            }  
12        }
13    }
14}