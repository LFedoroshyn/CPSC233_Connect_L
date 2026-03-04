/**
 * Board.java for CPSC 233 Assignment 1
 *
 * A Class to Create and Update the game board for the Modified Connect 4 game called Connect-L
 *
 * The class features functions that:
 *  build the board,
 *  update the board upon a play,
 *  search for winning plays to both end the game and provide hints,
 *  and end the game during a win or draw.
 * There are also a few helper functions to provide extra repeated functionality.
 *
 * This Class is relied on by Game.java to provide the game its main mechanical functionality.
 *
 * Functions between the comments on line 36 and 363 were written exclusively by Logan Fedoroshyn WITHOUT outside sources of the likes of ChatGPT or another student.
 * The rest of the code in Board.java was written by Professor Jonathan Hudson
 *
 * @author Logan Fedoroshyn, Jonathan Hudson
 * @email Logan.fedoroshyn@ucalgary.ca, jwhudson@ucalgary.ca
 * @version 12
 */
public class Board {

    /**
     * No piece in board (empty)
     */
    public static final int EMP = Game.EMP;
    /**
     * Connect-L Red Piece
     */
    public static final int RED = Game.RED;
    /**
     * Connect-L Blue Piece
     */
    public static final int BLU = Game.BLU;

    //Students should enter their functions below here

    /**
     * Builds the 2d integer array called board to the parameters declared size
     *
     * @param rows integer number of rows the 2d array will have
     * @param columns integer number of columns the 2d array will have
     * @return 2d array of ints = to 0, with its rows equal to the row parameter, and columns equal to the columns parameter
     */
    public static int[][] createBoard(int rows, int columns) {
        int[][] board = new int[rows][columns];

        //fills each row with 0's and fills the board with the 0 rows using nested for loops
        for (int i = 0; i <rowCount(board); i++) {
            for (int j = 0; j < columnCount(board); j++) {
                board[i][j] = EMP;
            }
        }
        return board;
    }

    /**
     * returns the amount of rows present in the board array
     *
     * @param board the 2d array to check length of
     * @return the integer length of board
     */
    public static int rowCount(int[][] board) {
        return board.length;
    }

    /**
     * returns the amount of columns present in the board array
     *
     * @param board the 2d array to check length of its rows
     * @return the integer length of a row of board
     */
    public static int columnCount(int[][] board) {
        return board[0].length;
    }

    /**
     * tests if a given 2d index is within the index limits of the given board 2d array
     *
     * @param board the 2d array to check its index limits
     * @param row the integer row index being tested
     * @param column the integer column index being tested
     * @return true if the index is within the board arrays index, false otherwise
     */
    public static boolean valid(int[][] board, int row, int column) {
        if (0 <= row && row < rowCount(board)) { //checks the row index is within the valid range
            if (0 <= column && column < columnCount(board)) { //checks the column index is within the valid range
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * tests if the game still has room in a column to play
     *
     * @param board the given 2d integer array,
     * @param column the integer index of which column is being tested
     * @return true if the top row of the board array at the given column index is empty, false if not
     */
    public static boolean canPlay(int[][] board, int column) {
        if (board[0][column] == EMP) { //checks if the top row at the given column index is filled with a 0 (EMP)
            return true;
        } else {
            return false;
        }
    }

    /**
     * updates the board with the next piece in the given column if the column is not full
     *
     * @param board the given 2d integer array,
     * @param column the integer index of which column is being played in
     * @param piece the integer value of which piece is being played, (either RED or BLUE)
     * @return integer value of the index of the row where the piece landed or -1 if the piece was not placed
     */
    public static int play(int[][] board, int column, int piece) {
        if (canPlay(board, column)) { //tests if the column has room left to be played in first
            for (int i = rowCount(board)-1;i>=0;i--){ //starts at the bottom row and loops backwards through the index's until the piece enters an empty space
                if (board[i][column] == EMP){
                    board[i][column] = piece;
                    return i;
                }
            }
        }
        return -1;
    }

    /**
     * removes the most recent played piece in a given column (the highest piece)
     *
     * @param board the given 2d integer array,
     * @param column the integer index of the column of which the top piece will be removed
     * @return integer value of the index of the row where the piece was removed, or -1 if no piece was removed
     */
    public static int removeLastPlay(int[][] board, int column) {
        for (int i = 0; i < rowCount(board); i++) {
            if (board[i][column] != EMP) { //removes the piece from the highest non-empty space in the given column
                board[i][column] = EMP;
                return i;
            }
        }
        return -1;
    }

    /**
     * tests if the board is full
     *
     * @param board the given 2d integer array
     * @return true if the board is full, false if there is at least one column with space
     */
    public static boolean full(int[][] board) {
        for (int i = 0; i < columnCount(board); i++) { //loops through each column to look for space
            if (canPlay(board,i)) return false;
        }
        return true;
    }

    /**
     * Searches a given row for a number of pieces in that row equal to the length int
     * and tests if there is a perpendicular piece at either end of the horizontal line
     *
     * @param board the given 2d integer array
     * @param row the index for the row being searched
     * @param piece the type of piece being tested for a win (an int)
     * @param length the winning length for the long edge for the L shape
     * @return true if the piece being tested formed a valid horizontal L shape for a win, false if not
     */
    public static boolean winInRow(int[][] board, int row, int piece, int length) {
        int numOfSubArrays = board[row].length - length + 1; //gives the number of 'length' sized sub arrays in the horizontal row
        //ex [0,1,1,0,2] has a length of 5, if the win length is 3, then there are 3 possible sub arrays to check for a win, [0,1,1],[1,1,0],[1,0,2]
        boolean couldWin;

        for (int i = 0; i < numOfSubArrays; i++) {//tests every length unless a win is found
            couldWin = true;
            for (int j = i; j < length+i; j++) { //checks if every int in the tested length is equal to piece
                if (board[row][j] != piece) {
                    couldWin = false; //if even one piece is either empty of the opposing piece the win for this length is set false

                }
            }
            if (couldWin) { //if a tested length has every piece, then any valid perpendicular piece is tested
                if (valid(board,row-1,i)) { //each if statement tests one of the 4 perpendicular pieces
                    if (board[row-1][i] == piece) return true;
                }
                if (valid(board,row-1,i+length-1)) {
                    if (board[row-1][i+length-1] == piece) return true;
                }
                if (valid(board,row+1,i)) {
                    if (board[row+1][i] == piece) return true;
                }
                if (valid(board,row+1,i+length-1)) {
                    if (board[row+1][i+length-1] == piece) return true;
                }
            }
        }
        return false; //if no win was found, then it returns false
    }

    /**
     * Searches a given column for a number of pieces in that column equal to the length int
     * and tests if there is a perpendicular piece at either end of the vertical line
     *
     * @param board the given 2d integer array
     * @param column the index for the column being searched
     * @param piece the type of piece being tested for a win (an int)
     * @param length the winning length for the long edge for the L shape
     * @return true if the piece being tested formed a valid vertical L shape for a win, false if not
     */
    public static boolean winInColumn(int[][] board, int column, int piece, int length) {
        int[] testedColumn = new int[rowCount(board)]; //creates a new array filled with only the values in board with index column
        for (int i = 0; i < rowCount(board); i++) {
            testedColumn[i] = board[i][column];
        }

        int numOfSubArrays = testedColumn.length - length + 1; //works the same as in the WinInRow function by testing sub arrays of the 'length' length
        boolean couldWin;

        for (int i = 0; i < numOfSubArrays; i++) { //tests for the long edge of the L shape, ensures each piece is equal to the piece being tested
            couldWin = true;
            for (int j = i; j < length+i; j++) {
                if (testedColumn[j] != piece) {
                    couldWin = false; //if a single piece doesn't equal the tested piece then this length is false

                }
            }
            if (couldWin) { //tests the up to 4 valid possible perpendicular pieces to search for a win
                if (valid(board,i,column-1)) {
                    if (board[i][column-1] == piece) return true;
                }
                if (valid(board,i,column+1)) {
                    if (board[i][column+1] == piece) return true;
                }
                if (valid(board,i+length-1,column-1)) {
                    if (board[i+length-1][column-1] == piece) return true;
                }
                if (valid(board,i+length-1,column+1)) {
                    if (board[i+length-1][column+1] == piece) return true;
                }
            }
        }
        return false;
    }

    /**
     * searches the full board 2d array for a diagonal backslash line of length 'length' made of 'piece' and a perpendicular 'piece' at either end
     *
     * @param board the given 2d integer array
     * @param piece the type of piece being tested for a win (an int)
     * @param length the winning length for the long edge for the L shape
     * @return true iff there is a diagonal backslash of int = piece and a perpendicular piece at either end, where the long end of L is of length 'length'
     */
    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length) {
        boolean couldWin;
        for (int i = 0; i < rowCount(board);i++){ //loops through each row index
            for (int j = 0; j < columnCount(board);j++){ //loops through each column index
                if (board[i][j] == piece) { //once a piece is found, it checks the piece right and below to find a diagonal
                    couldWin = true;
                    for (int n = 1; n<length; n++) { //checks every piece in the diagonal length from the first piece
                        if (valid(board, i + n, j + n)) { //ensures the diagonal space is valid (on the board)
                            if (board[i][j] != board[i + n][j + n]) {
                                couldWin = false;
                            }

                        } else {
                            couldWin = false;
                        }
                    }
                    if (couldWin) { //if the diagonal exists full of the tested piece and of length 'length' then it checks for perpendicular pieces
                        //each perpendicular piece is tested for validity and piece type
                        if (valid(board,i-1,j+1)) {
                            if (board[i-1][j+1] == piece) return true;
                        }
                        if (valid(board,i+1,j-1)) {
                            if (board[i+1][j-1] == piece) return true;
                        }
                        if (valid(board,i+length-2,j+length)) {
                            if (board[i+length-2][j+length] == piece) return true;
                        }
                        if (valid(board,i+length,j+length-2)) {
                            if (board[i+length][j+length-2] == piece) return true;
                        }

                    }
                }
            }
        }
        return false;
    }

    /**
     * searches the full board 2d array for a diagonal forward slash line of length 'length' made of 'piece' and a perpendicular 'piece' at either end
     *
     * @param board the given 2d integer array
     * @param piece the type of piece being tested for a win (an int)
     * @param length the winning length for the long edge for the L shape
     * @return true iff there is a diagonal forward slash of int = piece and a perpendicular piece at either end, where the long end of L is of length 'length'
     */
    public static boolean winInDiagonalForwardSlash(int[][] board, int piece, int length) {
        boolean couldWin;
        for (int i = 0; i < rowCount(board);i++){ //loops through each row index
            for (int j = 0; j < columnCount(board);j++){ //loops through each column index
                if (board[i][j] == piece) { //once a piece is found, the body of this statement checks the piece left and below to find a diagonal
                    couldWin = true;
                    for (int n = 1; n<length; n++) { //checks every piece in the diagonal length from the first piece
                        if (valid(board, i + n, j - n)) { //ensures the diagonal space is valid (on the board)
                            if (board[i][j] != board[i + n][j - n]) {
                                couldWin = false;
                            }

                        } else {
                            couldWin = false;
                        }
                    }
                    if (couldWin) { //if the diagonal exists full of the tested piece and of length 'length' then it checks for perpendicular pieces
                        //each perpendicular piece is tested for validity and piece type
                        if (valid(board,i+1,j+1)) {
                            if (board[i+1][j+1] == piece) return true;
                        }
                        if (valid(board,i-1,j-1)) {
                            if (board[i-1][j-1] == piece) return true;
                        }
                        if (valid(board,i+length-2,j+length-2)) {
                            if (board[i+length-2][j+length-2] == piece) return true;
                        }
                        if (valid(board,i+length,j+length)) {
                            if (board[i+length][j+length] == piece) return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Gives a hint of the winning play
     * Tests every possible play the user could make and if any wins returns the winning play
     *
     * @param board the given 2d integer array
     * @param piece the type of piece being tested for a win as a hint (an int)
     * @param length the winning length for the long edge for the L shape
     * @return a 1D integer array of length 2 where the array stores {row,column} of the hint
     */
    public static int[] hint(int[][] board, int piece, int length) {
        for (int column = 0; column < columnCount(board); column++){ //loops through every column
            if (canPlay(board,column)) {
                int row = play(board,column,piece); //places a piece in the current column
                if (won(board,piece,length)) { //tests for a win
                    removeLastPlay(board,column); //if the played piece won, it is removed and the location is returned
                    return new int[] {row,column};
                } else { //even without a win the piece is removed and the loop continues
                    removeLastPlay(board,column);
                }
            }
        }
        return new int[] {-1,-1}; //if by the end of the loop no win is found, then this array is returned
    }

    //Students should enter their functions above here
    /**
     * Is there a win in given board in any row of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any row
     * @return True if there is length in any row, False otherwise
     */
    private static boolean winInAnyRow(int[][] board, int piece, int length) {
        for (int row = 0; row < board.length; row++) {
            if (winInRow(board, row, piece, length)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Is there a win in given board in any column of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any column
     * @return True if there is length in any column, False otherwise
     */
    private static boolean winInAnyColumn(int[][] board, int piece, int length) {
        for (int col = 0; col < board[0].length; col++) {
            if (winInColumn(board, col, piece, length)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Is there a win in given board in any diagonal of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any diagonal
     * @return True if there is length in any diagonal /\, False otherwise
     */
    private static boolean winInAnyDiagonal(int[][] board, int piece, int length) {
        return winInDiagonalBackslash(board, piece, length) || winInDiagonalForwardSlash(board, piece, length);
    }

    /**
     * Has the given piece won the board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to check for a win
     * @return True if piece has won
     */
    public static boolean won(int[][] board, int piece, int length) {
        return winInAnyRow(board, piece, length) || winInAnyColumn(board, piece, length) || winInAnyDiagonal(board, piece, length);
    }

    /**
     * This function determines if the game is complete due to a win or tie by either player
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @return True if game is complete, False otherwise
     */
    public static boolean isGameOver(int[][] board, int length) {
        return full(board) || won(board, RED, length) || won(board, BLU, length);
    }

}
