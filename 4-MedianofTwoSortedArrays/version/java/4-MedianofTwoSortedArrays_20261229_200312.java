// Last updated: 29/12/2026, 20:03:12
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        if (nums1.length > nums2.length) {
4            return findMedianSortedArrays(nums2, nums1);
5        }
6        
7        int m = nums1.length;
8        int n = nums2.length;
9        int low = 0;
10        int high = m;
11        int totalElements = m + n;
12        int halfLen = (totalElements + 1) / 2;
13        
14        while (low <= high) {
15            int partitionX = (low + high) / 2;
16            int partitionY = halfLen - partitionX;
17            
18            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
19            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1[partitionX];
20            
21            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
22            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2[partitionY];
23            
24            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
25                if (totalElements % 2 != 0) {
26                    return (double) Math.max(maxLeftX, maxLeftY);
27                } 
28                else {
29                    return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
30                }
31            } 
32            else if (maxLeftX > minRightY) {
33                high = partitionX - 1;
34            } 
35            else {
36                low = partitionX + 1;
37            }
38        }
39        
40        return 0.0;
41    }
42}
43