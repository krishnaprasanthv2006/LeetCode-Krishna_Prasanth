// Last updated: 08/12/2026, 09:10:53
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        
4        HashMap<Integer,Integer> map=new HashMap<>();
5
6        for(int n:nums){
7            map.put(n,map.getOrDefault(n,0)+1);
8        }
9
10        boolean ans=false;
11        for(int n:nums){
12            if(map.get(n)>1){
13                ans=true;
14            }
15        }
16        return ans;
17    }
18}