// Last updated: 13/12/2026, 17:39:01
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3
4        int totalSum = 0;
5
6        for (int num : nums) {
7            totalSum += num;
8        }
9
10        int leftSum = 0;
11
12        for (int i = 0; i < nums.length; i++) {
13
14            int rightSum = totalSum - leftSum - nums[i];
15
16            if (leftSum == rightSum) {
17                return i;
18            }
19
20            leftSum += nums[i];
21        }
22
23        return -1;
24    }
25}