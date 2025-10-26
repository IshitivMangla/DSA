import java.util.ArrayList;
import java.util.List;

public class NQueens {

    static void nQueen(char[][] board, int row, List<List<String>> ans){
        int n = board.length;
        if (row==n) {
            List<String> l = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String str = "";
                for (int j = 0; j < n; j++) {
                    str += board[i][j];
                }
                l.add(str);
            }
            ans.add(l);
            return;
        }
        // using j for columns
        for(int j = 0; j < n; j++){
            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                nQueen(board, row+1, ans);
                board[row][j] = '.'; // backtracking
            }
        }   
    }

    static boolean isSafe(char[][] board, int row, int col){
        int n  = board.length;
        for (int i = 0; i < n; i++) {
            if (board[i][col]=='Q') {
                return false;
            }
        }
        for (int j = 0; j < n; j++) {
            if (board[row][j]=='Q') {
                return false;
            }
        }
        // checking for northEast
        int i = row;
        int j = col;
        while (i>=0 && j<n) {
            if (board[i][j]=='Q') {
                return false;
            }
            i--;
            j++;
        }
        // checking for northWest
        i = row;
        j = col;
        while (i>=0 && j>=0) {
            if (board[i][j]=='Q') {
                return false;
            }
            i--;
            j--;
        }
        return true;
    }

    public static List<List<String>> nQueen(int n){
        char[][] board = new char[n][n];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = '.';
            }
        }
        List<List<String>> ans = new ArrayList<>();
        nQueen(board, 0, ans);
        return ans;
    }

    public static void main(String[] args) {
        
        nQueen(4);
    }

}
