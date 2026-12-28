// Last updated: 28/12/2026, 18:30:22
1class Solution {
2    public boolean checkEqualPartitions(int[] nums, long target) {
3        int n = nums.length;
4        long total = 1;
5
6        for (int i = 0; i < n; i++) {
7            total *= nums[i];
8        }
9
10        if (total != target * target) {
11            return false;
12        }
13
14        for (int i = 1; i < (1 << n) - 1; i++) {
15            long product = 1;
16
17            for (int j = 0; j < n; j++) {
18                if ((i & (1 << j)) != 0) {
19                    product *= nums[j];
20
21                    if (product > target) {
22                        break;
23                    }
24                }
25            }
26
27            if (product == target) {
28                return true;
29            }
30        }
31
32        return false;
33    }
34}