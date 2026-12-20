// Last updated: 20/12/2026, 23:16:07
1class Solution {
2    public void rotate(int[][] matrix) {
3        for(int i = 0;i<matrix.length;i++){
4             int temp = 0;
5            for (int j = i+1;j<matrix[0].length;j++){
6                temp = matrix[i][j];
7                matrix[i][j] = matrix[j][i];
8                matrix[j][i] = temp;
9            }
10        }
11       
12        for(int i = 0;i<matrix.length;i++){
13             
14             int temp = 0;
15             int left = 0;
16             int right = matrix[0].length-1;
17             
18             while(left < right){
19                    temp = matrix[i][left] ;
20                    matrix[i][left] = matrix[i][right];
21                    matrix[i][right] = temp;
22                    left++;
23                    right--;
24             }
25             
26
27        }
28        for(int i=0;i<matrix.length;i++){
29            for(int j = 0;j<matrix[0].length;j++){
30                System.out.print(matrix[i][j]);
31            }
32            System.out.println();
33        }
34    }
35}