// Last updated: 20/12/2026, 23:12:12
1class Solution {
2    public void setZeroes(int[][] matrix) {
3        boolean firstRow = false;
4      boolean firstCol = false;
5    
6        int m = matrix.length; 
7        int n = matrix[0].length;
8
9      for(int i = 0;i<n;i++){
10            if(matrix[0][i] == 0)
11            firstRow = true;
12        }
13
14        for(int j=0;j<m;j++){
15            if(matrix[j][0] == 0)
16            firstCol = true;
17        }
18
19        for(int i = 1;i < m;i++){
20            for(int j = 1;j < n;j++){
21                if(matrix[i][j] == 0){
22                    matrix [0][j] = 0;
23                    matrix [i][0] = 0;
24                }
25            }
26        }
27        for(int i = 1;i < m;i++){
28            for(int j = 1;j < n;j++){
29                if(matrix[0][j] == 0 || matrix [i][0] == 0)
30                matrix[i][j] = 0;
31            }
32        }
33
34       if(firstRow)
35        for(int j = 0;j<n;j++)
36        matrix[0][j] = 0;
37
38        if(firstCol)
39        for(int i = 0;i<m;i++)
40        matrix[i][0] = 0;  
41
42        for(int i = 0;i<m;i++){
43            for(int j = 0;j<n;j++){
44                System.out.print(matrix[i][j]);
45            }
46            System.out.println();
47        }
48    }
49}