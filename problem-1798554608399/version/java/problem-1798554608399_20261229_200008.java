// Last updated: 29/12/2026, 20:00:08
1import java.util.*;
2
3class Solution {
4    public List<Integer> spiralOrder(int[][] matrix) {
5
6        List<Integer> result = new ArrayList<>();
7
8        int m = matrix.length;
9        int n = matrix[0].length;
10
11        int top = 0;
12        int bottom = m - 1;
13        int left = 0;
14        int right = n - 1;
15
16        while (top <= bottom && left <= right) {
17
18            for (int i = left; i <= right; i++) {
19                result.add(matrix[top][i]);
20            }
21            top++;
22
23            for (int i = top; i <= bottom; i++) {
24                result.add(matrix[i][right]);
25            }
26            right--;
27
28            if (top <= bottom) {
29                for (int i = right; i >= left; i--) {
30                    result.add(matrix[bottom][i]);
31                }
32                bottom--;
33            }
34
35            if (left <= right) {
36                for (int i = bottom; i >= top; i--) {
37                    result.add(matrix[i][left]);
38                }
39                left++;
40            }
41        }
42
43        return result;
44    }
45}