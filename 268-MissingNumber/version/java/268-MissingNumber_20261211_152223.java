// Last updated: 11/12/2026, 15:22:23
1class Solution {
2    public int missingNumber(int[] nums) {
3      int missing=0;
4      int n = nums.length;
5      int temp[]=new int [n+1];
6      
7      for (int i : nums)
8      temp[i]++;
9     System.out.print(temp);
10    for(int i = 0;i<temp.length;i++){
11        if (temp[i]==0)
12        missing = i;
13    } 
14    return missing;
15    }
16}