// Last updated: 13/12/2026, 12:03:09
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int i = 0;
4
5        for (int j = 1; j < nums.length; j++) {
6            if (nums[i] != nums[j]) {
7                i++;
8                nums[i] = nums[j];
9            }
10        }
11
12        return i + 1;
13    }
14}