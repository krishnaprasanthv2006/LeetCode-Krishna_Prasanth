// Last updated: 12/12/2026, 09:34:11
1class Solution {
2    public boolean isPalindrome(int x) {
3       int temp = Math.abs(x);
4       int digits = 0;
5       int rev =0;
6       while  (temp != 0 ){
7        digits = temp % 10;
8        rev = rev*10 + digits;
9        temp/=10;
10       }
11       return rev == x;
12    }
13}