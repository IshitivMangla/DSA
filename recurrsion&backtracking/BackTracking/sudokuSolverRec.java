public class sudokuSolverRec {

    // Function to check if it is safe to place num at mat[row][col]
    static boolean isSafe(int[][] board, int row, int col, int num) {
         // check row
         for(int j = 0; j<9; j++){
            if (board[row][j]==num) {
                return false;
            }
        }
        // check col
        for(int i = 0; i<9; i++){
            if (board[i][col]==num) {
                return false;
            }
        }
        // check 3x3 grid
        int sRow = row/3*3; // 7/3*3 gives 6 due to order of operations
        int sCol = col/3*3;
        for (int i = sRow; i < sRow+3; i++) {
            for (int j = sCol; j < sCol+3; j++) {
                if (board[i][j]==num) {
                    return false;
                } 
            }
        }
        return true;
    }

    // Function to solve the Sudoku problem
    static boolean solveSudokuRec(int[][] mat, int row, int col) {
      
        // base case: Reached nth column of the last row
        if (row == 8 && col == 9)
            return true;

        // If last column of the row go to the next row
        if (col == 9) {
            row++;
            col = 0;
        }

        // If cell is already occupied then move forward
        if (mat[row][col] != 0)
            return solveSudokuRec(mat, row, col + 1);

        for (int num = 1; num <= 9; num++) {
          
            // If it is safe to place num at current position
            if (isSafe(mat, row, col, num)) {
                mat[row][col] = num;
                if (solveSudokuRec(mat, row, col + 1))
                    return true;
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
            {0, 0, 0, 0, 9, 0, 0, 2, 0},
            {4, 0, 2, 5, 0, 0, 0, 6, 0},
            {0, 5, 3, 0, 7, 0, 0, 4, 0},
            {0, 7, 8, 0, 0, 1, 0, 0, 0},
            {9, 0, 0, 0, 5, 0, 0, 0, 0},
            {0, 4, 0, 6, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 7, 0, 0, 2},
            {5, 0, 0, 0, 4, 0, 7, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 0, 6}
        };

        solveSudoku(mat);

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println();
        }
    }
}
