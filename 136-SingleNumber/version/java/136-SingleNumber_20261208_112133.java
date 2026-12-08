// Last updated: 08/12/2026, 11:21:33
1class Solution {
2    public int singleNumber(int[] nums) {
3        int ans =0;
4        
5        for(int n : nums)
6        ans = ans ^ n;
7        return ans;
8    }
9}