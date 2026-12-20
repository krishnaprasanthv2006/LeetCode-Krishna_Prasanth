// Last updated: 20/12/2026, 23:17:01
1class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3      int top = 0;
4      int left = 0;
5      int bottom = matrix.length-1;
6      int right = matrix[0].length-1; 
7
8      List <Integer> list = new ArrayList<>();
9      while (top <= bottom && left<= right){
10        
11        for(int i=left;i<=right;i++)
12            list.add(matrix[top][i]);
13        top++;
14        
15        
16        for(int i=top;i<=bottom;i++)
17            list.add(matrix[i][right]);
18        right--;
19        
20        if (top<=bottom){
21        for(int i=right;i>=left;i--)
22            list.add(matrix[bottom][i]);
23        bottom--;
24        }
25
26        if(left <= right){
27        for(int i=bottom;i>=top;i--)
28            list.add(matrix[i][left]);
29        left++;       
30      } 
31      }
32      return list;
33
34    }
35}