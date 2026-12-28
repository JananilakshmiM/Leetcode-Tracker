// Last updated: 28/12/2026, 11:58:08
1class Solution {
2    public int arraySign(int[] nums) {
3        int n = nums.length;
4        int count = 0;
5        for(int i = 0; i < n; i++) {
6                if(nums[i] == 0) {
7                return 0;
8            }
9            if(nums[i] < 0) {
10                count++;
11            }
12        }
13        if(count % 2 == 0) {
14            return 1;
15        }
16        return -1;
17    }
18}