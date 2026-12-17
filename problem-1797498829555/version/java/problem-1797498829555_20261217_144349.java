// Last updated: 17/12/2026, 14:43:49
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int maxSum = Integer.MIN_VALUE;
5        for(int num : nums ){
6            sum+=num;
7            maxSum = Math.max(sum,maxSum);
8
9            if (sum < 0)
10            sum = 0 ;
11        }
12        return maxSum;
13    }
14}