// Last updated: 12/12/2026, 09:28:31
1class Solution {
2    public int reverse(int x) {
3        int rev=0,digits=0;
4        while(x!=0) {
5		digits= x%10;  
6		x/=10;
7
8        if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE/10 && digits >  7))
9        return 0;
10
11        if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE/10 && digits <  -8))
12        return 0;
13
14        rev=rev*10+digits;  
15    }
16    return rev;
17
18}
19}