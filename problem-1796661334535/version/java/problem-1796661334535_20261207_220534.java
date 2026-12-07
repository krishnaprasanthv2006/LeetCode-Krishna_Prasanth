// Last updated: 07/12/2026, 22:05:34
1class Solution {
2    public int climbStairs(int n) {
3        int first=1,second=1,sum=0;
4        if (n==0 || n == 1||n==2||n==3)
5        return n;
6        for (int i = 0;i<n-1;i++){
7            sum=first+second;
8            first = second;
9            second = sum;
10        }
11        return sum;
12    }
13}