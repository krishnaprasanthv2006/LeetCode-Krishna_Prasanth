// Last updated: 24/12/2026, 10:34:12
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
18  
19
20            else if (nums[curr] == 1 )
21            curr++;
22
23            else {
24                temp = nums[curr];
25                nums[curr] = nums[low];
26                nums[low] = temp;
27                low++;
28                curr++;
29            }
30        }
31    }
32}