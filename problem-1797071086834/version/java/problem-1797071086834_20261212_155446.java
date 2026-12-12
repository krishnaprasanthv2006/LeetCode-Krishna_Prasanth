// Last updated: 12/12/2026, 15:54:46
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase();
4        s = s.replaceAll("[^a-zA-Z0-9]", "");
5        int i = 0,j=s.length()-1;
6        while(i < j){
7            if (s.charAt(i) != s.charAt(j))
8                return false;
9                i++;
10                j--;
11        }
12        return true;
13    }
14}