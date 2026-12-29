
public class sudoku {
    static boolean isSafeToPlace(char[][] board, char charvalue, int rowIndex, int colIndex) {
        // Check horizontal row
        for (int col = 0; col < 9; col++) {
            if (board[rowIndex][col] == charvalue) { // Fixed: col instead of colIndex
                return false;
            }
        }

        // Check vertical column
        for (int row = 0; row < 9; row++) {
            if (board[row][colIndex] == charvalue) {
                return false;
            }
        }

        // Check current 3x3 sub-box
        int startrow = rowIndex - rowIndex % 3; // Fixed: % instead of &
        int startcol = colIndex - colIndex % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int actualrow = startrow + i;
                int actualcol = startcol + j;
                if (board[actualrow][actualcol] == charvalue) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean findEmptyCell(char[][] board, int[] emptyCell) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    emptyCell[0] = i;
                    emptyCell[1] = j;
                    return true;
                }
            }
        }
        return false;
    }

    static boolean solveSudokuHelper(char[][] board) {
        int[] emptyCell = new int[2];
        if (!findEmptyCell(board, emptyCell)) {
            return true;
        }

        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];

        for (int value = 1; value <= 9; value++) {
            char charvalue = (char) (value + '0');
            if (isSafeToPlace(board, charvalue, rowIndex, colIndex)) {
                board[rowIndex][colIndex] = charvalue;
                if (solveSudokuHelper(board)) {
                    return true;
                }
                board[rowIndex][colIndex] = '.';
            }
        }
        return false;
    }

    public void solveSudoku(char[][] board) { // Fixed casing
        solveSudokuHelper(board);
    }

    public static void main(String args[]) {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        sudoku solver = new sudoku(); // Fixed class name casing
        solver.solveSudoku(board);

        System.out.println("Solved Sudoku Board:");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}

