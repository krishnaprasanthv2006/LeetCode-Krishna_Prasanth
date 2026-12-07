// Last updated: 07/12/2026, 21:19:07
1class Solution {
2    public int fib(int n) {
3        int first,second,sum;
4        first=0;second=1;sum=0;
5        if (n==0 || n == 1)
6        return n;
7        for (int i = 0;i<n-1;i++){
8            sum=first+second;
9            first = second;
10            second = sum;
11        }
12        return sum;
13    }
14}