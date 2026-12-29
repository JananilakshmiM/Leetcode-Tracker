// Last updated: 29/12/2026, 14:21:28
1class Solution {
2    public int[] plusOne(int[] digits) {
3        int n = digits.length;
4        for(int i = n - 1; i >= 0; i--) {
5            if(digits[i] < 9) {
6                digits[i] = digits[i] + 1;
7                return digits;
8            }
9        digits[i] = 0;
10        }
11        int[] result = new int[n+1];
12        result[0] = 1;
13        return result;
14    }
15}