// Last updated: 11/12/2026, 12:02:06
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int currCount = 0;
4        int maxCount = 0;
5
6        for (int num : nums){
7        
8        if(num == 1){
9            currCount++;
10
11        if(currCount > maxCount) 
12            maxCount = currCount;
13        }
14        else 
15                currCount = 0;
16        }
17        return maxCount;
18    }
19}