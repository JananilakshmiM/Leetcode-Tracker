// Last updated: 29/12/2026, 18:34:31
1class Solution {
2    public int maxProfit(int[] prices) {
3        int profit = 0;
4        int costPrice = prices[0];
5        int sellingPrice = prices[0];
6
7
8        for (int price : prices) {
9            if (costPrice >= price) {
10                costPrice = price;
11                sellingPrice = price;
12            } else if (sellingPrice < price) {
13                sellingPrice = price;
14                profit = Math.max(profit, sellingPrice - costPrice);
15            }
16        }
17
18
19        return profit;
20    }
21}