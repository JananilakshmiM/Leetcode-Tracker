// Last updated: 29/12/2026, 19:53:11
1import java.util.*;
2
3class Solution {
4    public List<List<Integer>> threeSum(int[] nums) {
5
6        List<List<Integer>> result = new ArrayList<>();
7
8        Arrays.sort(nums);
9
10        int n = nums.length;
11
12        for (int i = 0; i < n - 2; i++) {
13
14            if (i > 0 && nums[i] == nums[i - 1]) {
15                continue;
16            }
17
18            int left = i + 1;
19            int right = n - 1;
20
21            while (left < right) {
22
23                int sum = nums[i] + nums[left] + nums[right];
24
25                if (sum == 0) {
26
27                    result.add(Arrays.asList(
28                        nums[i], nums[left], nums[right]
29                    ));
30
31                    left++;
32                    right--;
33
34                    while (left < right && nums[left] == nums[left - 1]) {
35                        left++;
36                    }
37
38                    while (left < right && nums[right] == nums[right + 1]) {
39                        right--;
40                    }
41
42                } else if (sum < 0) {
43                    left++;
44                } else {
45                    right--;
46                }
47            }
48        }
49
50        return result;
51    }
52}
53