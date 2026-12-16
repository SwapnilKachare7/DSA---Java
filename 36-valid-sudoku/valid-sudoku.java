class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for(int row = 0; row < 9; row++){
            for(int col = 0; col < 9; col++){
                if(board[row][col] == '.'){
                    continue;
                }

                int d = board[row][col] - '1';
                int b = (row / 3) * 3 + (col / 3);

                if(rows[row][d] || cols[col][d] || boxes[b][d]){
                    return false;
                }

                rows[row][d] = true;
                cols[col][d] = true;
                boxes[b][d] = true;
            }
        }
        return true;
    }
}