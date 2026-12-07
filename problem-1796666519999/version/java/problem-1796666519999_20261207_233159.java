// Last updated: 07/12/2026, 23:31:59
1class Solution {
2    public int maxProfit(int[] prices) {
3       int minPrice=Integer.MAX_VALUE,res=0;
4       for(int i =0;i<prices.length;i++){
5
6           minPrice=(prices[i]<minPrice) ? prices[i]:minPrice;
7            res = (prices[i]-minPrice > res) ?prices[i]-minPrice:res;
8                
9                
10            }
11             return res;
12        }
13}