// Last updated: 24/12/2026, 13:50:26
1class Solution {
2    public void sortColors(int[] nums) {
3        int low = 0 ;
4        int curr = 0;
5        int high = nums.length-1;
6        int temp = 0;
7
8        while(curr <= high){
9            
10            if (nums[curr] == 2 )
11            {
12                temp = nums[curr];
13                nums[curr] = nums[high];
14                nums[high] = temp;
15                high--;
16            }
17
18            else if (nums[curr] == 0)
19            {
20                temp = nums[curr];
21                nums[curr] = nums[low];
22                nums[low] = temp;
23                low++;
24                curr++;
25            }
26
27            else {
28               curr++; 
29            }
30        }
31    }
32}