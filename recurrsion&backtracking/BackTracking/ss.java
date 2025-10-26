public class ss {

    static boolean isSafe(int[][] board, int row, int col, int num) {
        for(int j = 0; j<9; j++){
            if (board[row][j]==num) return false;
        }
        for(int i = 0; i<9; i++){
            if (board[i][col]==num) return false;
        }
        int sRow = row/3*3; int sCol = col/3*3;
        for (int i = sRow; i < sRow+3; i++) {
            for (int j = sCol; j < sCol+3; j++) {
                if (board[i][j]==num) return false; 
            }
        }
        return true;
    }
    static boolean solveSudokuRec(int[][] mat, int row, int col) {
        if (row == 8 && col == 9) return true;
        if (col == 9) {
            row++;
            col = 0;
        }
        if (mat[row][col] != 0) return solveSudokuRec(mat, row, col + 1);
        for (int num = 1; num <= 9; num++) {
            if (isSafe(mat, row, col, num)) {
                mat[row][col] = num;
                if (solveSudokuRec(mat, row, col + 1)) return true;
                mat[row][col] = 0;
            }
        }
        return false;
    }
    static void solveSudoku(int[][] mat) {
        solveSudokuRec(mat, 0, 0);
    }

    public static void main(String[] args) {
        int[][] mat = {
            {3, 0, 6, 5, 0, 8, 4, 0, 0},
            {5, 2, 0, 0, 0, 0, 0, 0, 0},
            {0, 8, 7, 0, 0, 0, 0, 3, 1},
            {0, 0, 3, 0, 1, 0, 0, 8, 0},
            {9, 0, 0, 8, 6, 3, 0, 0, 5},
            {0, 5, 0, 0, 9, 0, 6, 0, 0},
            {1, 3, 0, 0, 0, 0, 2, 5, 0},
            {0, 0, 0, 0, 0, 0, 0, 7, 4},
            {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };

        solveSudoku(mat);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println();
        }
    }
}

