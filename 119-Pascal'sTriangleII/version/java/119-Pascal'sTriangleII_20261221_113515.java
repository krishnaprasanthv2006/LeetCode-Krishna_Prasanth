// Last updated: 21/12/2026, 11:35:15
1class Solution {
2    public List<Integer> getRow(int rowIndex) {
3        return solve(rowIndex); 
4    }
5    public List<Integer> solve(int j){
6         List <Integer> list = new ArrayList<>();
7         long res = 1;
8
9         for(int i = 0;i<=j;i++){
10         list.add((int)res);
11
12         if (i < j){
13            res = res*(j-i);
14            res = res/(i+1);
15         }
16    }
17    return list; 
18    }
19   
20}