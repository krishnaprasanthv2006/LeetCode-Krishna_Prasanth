// Last updated: 17/12/2026, 20:18:58
1class Solution {
2    public int missingNumber(int[] nums) {
3    //   int missing=0;
4    //   int n = nums.length;
5    //   int temp[]=new int [n+1];
6      
7    //   for (int i : nums)
8    //   temp[i]++;
9     
10    // for(int i = 0;i<temp.length;i++){
11    //     if (temp[i]==0)
12    //     return i;
13    // } 
14    // return -1;
15    int xor =0;
16    for(int i = 0;i<nums.length;i++){
17        xor = xor ^ nums[i] ^ i ;
18    }
19    xor ^= nums.length;
20    return xor;
21    }
22}