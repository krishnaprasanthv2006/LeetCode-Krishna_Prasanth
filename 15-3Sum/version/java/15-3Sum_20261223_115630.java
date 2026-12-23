// Last updated: 23/12/2026, 11:56:30
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List <List<Integer>> subset = new ArrayList<>();
4        Arrays.sort(nums);
5        
6        for (int i = 0 ;i < nums.length-2;i++){
7            if (i > 0 && nums[i]==nums[i-1])
8            continue;
9
10            int j = i+1;
11            int k = nums.length-1;
12            
13            while (j < k){
14                int sum = nums[i]+nums[j]+nums[k];
15
16                if (sum > 0)
17                k--;
18
19                else if (sum < 0)
20                j++;
21
22                else {
23                    List<Integer> triplet  = new ArrayList<>();
24                    triplet.add(nums[i]);
25                    triplet.add(nums[j]);
26                    triplet.add(nums[k]);
27                    subset.add(triplet);
28                    j++;
29                    k--;
30
31                    while (j < k && nums[j]==nums[j-1])
32                    j++;
33                    
34                    while(k > j && nums[k] == nums[k+1])
35                    k--;
36                }
37            }
38        }  
39        return subset;
40    }
41}