// Last updated: 21/12/2026, 22:53:53
1import java.util.*;
2
3class Solution {
4    private List<List<String>> res = new ArrayList<>();
5    private boolean[] cols;
6    private boolean[] posDiag;
7    private boolean[] negDiag;
8
9    public List<List<String>> solveNQueens(int n) {
10        char[][] board = new char[n][n];
11        for (int i = 0; i < n; i++) {
12            Arrays.fill(board[i], '.');
13        }
14        
15        cols = new boolean[n];
16        posDiag = new boolean[2 * n];
17        negDiag = new boolean[2 * n];
18        
19        backtrack(0, n, board);
20        return res;
21    }
22
23    private void backtrack(int r, int n, char[][] board) {
24        if (r == n) {
25            res.add(construct(board));
26            return;
27        }
28
29        for (int c = 0; c < n; c++) {
30            // Check conflicts; added offset (n - 1) to negDiag to prevent negative indexing
31            if (cols[c] || posDiag[r + c] || negDiag[r - c + n - 1]) {
32                continue;
33            }
34
35            // Place queen
36            board[r][c] = 'Q';
37            cols[c] = true;
38            posDiag[r + c] = true;
39            negDiag[r - c + n - 1] = true;
40
41            backtrack(r + 1, n, board);
42
43            // Backtrack
44            board[r][c] = '.';
45            cols[c] = false;
46            posDiag[r + c] = false;
47            negDiag[r - c + n - 1] = false;
48        }
49    }
50
51    private List<String> construct(char[][] board) {
52        List<String> internal = new ArrayList<>();
53        for (int i = 0; i < board.length; i++) {
54            internal.add(new String(board[i]));
55        }
56        return internal;
57    }
58}
59