// Last updated: 31/12/2026, 14:17:49
1class Solution {
2    public String longestPalindrome(String s) {
3        int maxLen=0;
4        String result="";
5        int t=s.length();
6        for(int i=0; i<t; i++) {
7            for(int j=i; j<t; j++) {
8                String sub = s.substring(i,j+1);
9                int start=0;
10                int end=sub.length()-1;
11                boolean isPalindrome=true;
12                while(start<end){
13                    if(sub.charAt(start) != sub.charAt(end)) {
14                        isPalindrome=false;
15                        break;
16                        }
17                        start++;
18                        end--;
19                        }
20                        if(isPalindrome && sub.length() > maxLen) {
21                            maxLen = sub.length();
22                            result = sub;
23                            }
24                            }
25                            }
26        return result;
27    }
28}