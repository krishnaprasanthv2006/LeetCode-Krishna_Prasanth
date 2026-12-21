// Last updated: 21/12/2026, 09:54:35
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3        
4        List<List<Integer>> result = new ArrayList<>();
5        
6        for (int i = 0;i<numRows;i++){
7            result.add(solve(i));
8        }
9        return result;
10    }
11       public List<Integer> solve (int j){
12            List <Integer> row = new ArrayList<>();
13            long res = 1;
14            for(int i = 0;i<=j;i++){
15                row.add((int) res);
16                if(i<j){
17                    res = res*(j-i);
18                    res = res /(i+1);
19                }
20            }
21            return row;
22        }
23}