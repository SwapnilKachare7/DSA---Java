class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];

        for(char[] row : board)
            Arrays.fill(row, '.');

        backtrack(0, board, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1], res);
        return res;
    }

    private void backtrack(int r, char[][] board, boolean[] cols, boolean[] diag, boolean[] anti, List<List<String>> result){
        int n = board.length;

        if(r == n){
            List<String> list = new ArrayList<>(n);
            for(char[] row : board)
                list.add(new String(row));
            result.add(list);
            return;
        }

        for (int c = 0; c < n; c++) {
            int d = r - c + n - 1;  
            int a = r + c;
            if (cols[c] || diag[d] || anti[a]) continue;

            cols[c] = diag[d] = anti[a] = true;
            board[r][c] = 'Q';

            backtrack(r + 1, board, cols, diag, anti, result);

            cols[c] = diag[d] = anti[a] = false;
            board[r][c] = '.';
        }
    }
}