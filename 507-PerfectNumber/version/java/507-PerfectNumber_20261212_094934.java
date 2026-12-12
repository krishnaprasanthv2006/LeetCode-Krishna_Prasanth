// Last updated: 12/12/2026, 09:49:34
1class Solution {
2    public boolean checkPerfectNumber(int num) {
3       int factors,sum=0;
4        for (int i=1;i<=num/2;i++){
5            if(num%i==0)
6            sum+=i;
7        }
8        return sum==num; 
9    }
10}