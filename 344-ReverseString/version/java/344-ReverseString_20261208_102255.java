// Last updated: 08/12/2026, 10:22:55
1class Solution {
2    public void reverseString(char[] s) {
3        int i =0,j=s.length-1;char temp=0;
4        while(i<j){
5            temp=s[i];
6            s[i] = s[j];
7            s[j] = temp;
8            i++;
9            j--;
10        }
11        for (char ch : s)
12        System.out.print(ch);
13        
14    }
15}