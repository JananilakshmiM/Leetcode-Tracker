// Last updated: 29/12/2026, 18:13:48
1class Solution {
2    public int majorityElement(int[] nums) {
3        int n = nums.length;
4        for(int i=0; i<n; i++) {
5            int count = 1;
6            for(int j=i+1; j<n; j++) {
7                if(nums[i] == nums[j]) {
8                    count++;
9                }
10            }
11                if(count > n/2) {
12                    return nums[i];
13                }
14            }
15        return -1;    
16    }
17}