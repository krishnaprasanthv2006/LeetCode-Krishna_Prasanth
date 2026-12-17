// Last updated: 17/12/2026, 11:03:25
1class Solution {
2    public int[] rearrangeArray(int[] nums) {
3        int pos = 0;
4        int neg = 1;
5
6        int arr[] = new int [nums.length];
7        for (int i=0;i<nums.length;i++){
8            if (nums[i] > 0){
9                arr[pos] = nums[i];
10                pos+=2;
11            }
12
13            else {
14                arr[neg] = nums[i];
15                neg+=2;
16             }   
17            }
18            return arr;
19        }
20    }