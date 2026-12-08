// Last updated: 08/12/2026, 09:50:38
1class Solution {
2    public void moveZeroes(int[] nums) {
3       
4        int j=0,temp=0;
5        
6        for (int i=0;i<nums.length;i++){
7            if (nums[i]!=0){
8                temp=nums[j];
9                nums[j]=nums[i];
10                nums[i]=temp;
11               j++;
12            }
13          
14        }
15         for (int n : nums)
16           System.out.print(n);
17    }
18}