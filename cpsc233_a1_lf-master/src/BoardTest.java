import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * CPSC 233 W25 Assignment 1 BoardTest Starter File
 * Holds a helper deep copy and example tests of deep copy
 * holds tests for the 13 functions written by Logan Fedoroshyn
 *
 *
 * @author Logan Fedoroshyn, Jonathan Hudson
 * @email Logan.fedoroshyn@ucalgary.ca, jwhudson@ucalgary.ca
 * @version 12
 */
public class BoardTest {

    /**
     * Used to make a copy of board before functions run, so that verify a function was non-destructive on board is easy
     * @param board The board to make deep copy of
     * @return A deep copy of given board
     */
    public int[][] deepCopy(int[][] board) {
        int[][] copy = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            copy[i] = Arrays.copyOf(board[i], board[i].length);
        }
        return copy;
    }

    @Test
    public void deepCopyTestWithoutDeepEquals() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertEquals(expected[0][0], actual[0][0]);
        assertEquals(expected[0][1], actual[0][1]);
    }


    @Test
    public void deepCopyTestNoChange() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestChangeEntryIn2D() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0][0] = 99;
        assertFalse(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffButIdenticalArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0,1};
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0, 99};
        assertFalse(Arrays.deepEquals(expected, actual));
    }

    /*
    Tests for createBoard Function:
     */

    @Test
    public void createBoardSize_4_4() {
        //input
        int rows = 4;
        int columns = 4;

        //expected output
        int[][] expected = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}};

        //output
        int[][] actual = Board.createBoard(rows,columns);

        //comparison
        assertArrayEquals(expected, actual, "test that createBoard returns board of that is of size 4,4 filled with EMP");
    }
    @Test
    public void createBoardSize_8_8() {
        //input
        int rows = 8;
        int columns = 8;

        //expected output
        int[][] expected = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };

        //output
        int[][] actual = Board.createBoard(rows,columns);

        //comparison
        assertArrayEquals(expected, actual, "test that createBoard returns board of that is of size 8,8 filled with EMP");
    }
    @Test
    public void createBoardSize_8_4() {
        //input
        int rows = 8;
        int columns = 4;

        //expected output
        int[][] expected = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };

        //output
        int[][] actual = Board.createBoard(rows,columns);

        //comparison
        assertArrayEquals(expected, actual, "test that createBoard returns board of that is of size 8,4 filled with EMP");
    }
    @Test
    public void createBoardSize_4_8() {
        //input
        int rows = 4;
        int columns = 8;

        //expected output
        int[][] expected = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };

        //output
        int[][] actual = Board.createBoard(rows,columns);

        //comparison
        assertArrayEquals(expected, actual, "test that createBoard returns board of that is of size 4,8 filled with EMP");
    }
    @Test
    public void createBoardSize_7_6() {
        //input
        int rows = 7;
        int columns = 6;

        //expected output
        int[][] expected = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
        };

        //output
        int[][] actual = Board.createBoard(rows,columns);

        //comparison
        assertArrayEquals(expected, actual, "test that createBoard returns board of that is of size 7,6 filled with EMP");
    }

    /*
    rowCount function tests:
    */

    @Test
    public void rowCountSize4() {
        //input
        int[][] boardWith4Row = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 4;
        //output
        int actual = Board.rowCount(boardWith4Row);
        //comparison
        assertEquals(expected, actual, "testing for board with 4 rows");
    }
    @Test
    public void rowCountSize5() {
        //input
        int[][] boardWith5Row = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 5;
        //output
        int actual = Board.rowCount(boardWith5Row);
        //comparison
        assertEquals(expected, actual, "testing for board with 5 rows");
    }
    @Test
    public void rowCountSize6() {
        //input
        int[][] boardWith6Row = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 6;
        //output
        int actual = Board.rowCount(boardWith6Row);
        //comparison
        assertEquals(expected, actual, "testing for board with 6 rows");
    }
    @Test
    public void rowCountSize7() {
        //input
        int[][] boardWith7Row = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 7;
        //output
        int actual = Board.rowCount(boardWith7Row);
        //comparison
        assertEquals(expected, actual, "testing for board with 7 rows");
    }
    @Test
    public void rowCountSize8() {
        //input
        int[][] boardWith8Row = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 8;
        //output
        int actual = Board.rowCount(boardWith8Row);
        //comparison
        assertEquals(expected, actual, "testing for board with 8 rows");
    }

    /*
    columnCount function tests:
    */

    @Test
    public void columnCountSize4() {
        //input
        int[][] boardWith4Col = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 4;
        //output
        int actual = Board.columnCount(boardWith4Col);
        //comparison
        assertEquals(expected, actual, "testing for board with 4 Columns");
    }
    @Test
    public void columnCountSize5() {
        //input
        int[][] boardWith5Col = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                };
        //expected
        int expected = 5;
        //output
        int actual = Board.columnCount(boardWith5Col);
        //comparison
        assertEquals(expected, actual, "testing for board with 5 Columns");
    }
    @Test
    public void columnCountSize6() {
        //input
        int[][] boardWith6Col = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 6;
        //output
        int actual = Board.columnCount(boardWith6Col);
        //comparison
        assertEquals(expected, actual, "testing for board with 6 Columns");
    }
    @Test
    public void columnCountSize7() {
        //input
        int[][] boardWith7Col = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 7;
        //output
        int actual = Board.columnCount(boardWith7Col);
        //comparison
        assertEquals(expected, actual, "testing for board with 7 Columns");
    }
    @Test
    public void columnCountSize8() {
        //input
        int[][] boardWith8Col = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        //expected
        int expected = 8;
        //output
        int actual = Board.columnCount(boardWith8Col);
        //comparison
        assertEquals(expected, actual, "testing for board with 8 Columns");
    }

     /*
    valid function tests:
    */

    @Test
    public void isValid() { //tests valid row and column index
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };
        int row = 2;
        int col = 0;
        //output
        boolean output = Board.valid(board,row,col);
        //comparison
        assertTrue(output);
    }

    @Test
    public void isInvalid1() { //tests invalid row and valid column
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };
        int row = 4;
        int col = 0;
        //output
        boolean output = Board.valid(board,row,col);
        //comparison
        assertFalse(output);
    }
    @Test
    public void isInvalid2() { //tests valid row and invalid column
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };
        int row = 3;
        int col = 6;
        //output
        boolean output = Board.valid(board,row,col);
        //comparison
        assertFalse(output);
    }
    @Test
    public void isInvalid3() { //tests invalid row and invalid column
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        int row = 6;
        int col = 10;
        //output
        boolean output = Board.valid(board,row,col);
        //comparison
        assertFalse(output);
    }
    @Test
    public void isInvalid4() { //tests negative row and column index
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        int row = -1;
        int col = -5;
        //output
        boolean output = Board.valid(board,row,col);
        //comparison
        assertFalse(output);
    }

    /*
    Tests for the canPlay function
     */

    @Test
    public void canPlayTrue1() {//tests an empty board
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}};
        int col = 2;
        //output
        boolean output = Board.canPlay(board,col);
        //comparison
        assertTrue(output);
    }

    @Test
    public void canPlayTrue2() {//tests an empty column
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};
        int col = 2;
        //output
        boolean output = Board.canPlay(board,col);
        //comparison
        assertTrue(output);
    }
    @Test
    public void canPlayTrue3() {//tests a non-empty column with space
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};
        int col = 1;
        //output
        boolean output = Board.canPlay(board,col);
        //comparison
        assertTrue(output);
    }

    @Test
    public void canPlayFalse1() {//tests a full board
        //input
        int[][] board = {
                {Board.RED,Board.RED,Board.BLU,Board.BLU},
                {Board.BLU,Board.BLU,Board.RED,Board.RED},
                {Board.RED,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.BLU,Board.BLU,Board.BLU}};
        int col = 2;
        //output
        boolean output = Board.canPlay(board,col);
        //comparison
        assertFalse(output);
    }

    @Test
    public void canPlayFalse2() {//tests a full column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};
        int col = 0;
        //output
        boolean output = Board.canPlay(board,col);
        //comparison
        assertFalse(output);
    }

    /*
    Play function tests below
     */

    @Test
    public void playTest1() { //play a red piece in empty column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};
        int col = 2;
        int piece = Board.RED;
        //expected
        int expectedRow = 3;
        //actual
        int actualRow = Board.play(board,col,piece);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void playTest2() { //play a blue piece in empty column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.EMP,Board.RED,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.BLU,Board.EMP,Board.BLU},
                {Board.RED,Board.EMP,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.EMP,Board.BLU,Board.RED,Board.RED}};
        int col = 1;
        int piece = Board.BLU;
        //expected
        int expectedRow = 5;
        //actual
        int actualRow = Board.play(board,col,piece);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void playTest3() { //play a red piece in a non-empty column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.EMP,Board.RED,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.BLU,Board.EMP,Board.BLU},
                {Board.RED,Board.EMP,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.EMP,Board.BLU,Board.RED,Board.RED}};
        int col = 2;
        int piece = Board.RED;
        //expected
        int expectedRow = 1;
        //actual
        int actualRow = Board.play(board,col,piece);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void playTest4() {//play a blue piece in a non-empty column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};
        int col = 1;
        int piece = Board.BLU;
        //expected
        int expectedRow = 0;
        //actual
        int actualRow = Board.play(board,col,piece);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void playTest5() { //play a red piece in a full column
        //input
        int[][] board =  {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.EMP,Board.RED,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.BLU,Board.EMP,Board.BLU},
                {Board.RED,Board.EMP,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.EMP,Board.BLU,Board.RED,Board.RED}};
        int col = 0;
        int piece = Board.RED;
        //expected
        int expectedRow = -1;
        //actual
        int actualRow = Board.play(board,col,piece);
        //comparison
        assertEquals(expectedRow,actualRow);
    }


      /*
    removeLastPlay function tests below
     */
    @Test
    public void removeTest1() { //remove when highest piece is at row = 0
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };
        int col = 0;
        //expected output
        int expectedRow = 0;
        //actual output
        int actualRow = Board.removeLastPlay(board,col);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void removeTest2() { //remove when highest piece is at row = 2
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };
        int col = 1;
        //expected output
        int expectedRow = 2;
        //actual output
        int actualRow = Board.removeLastPlay(board,col);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void removeTest3() { //remove when highest piece is at row = 4
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };
        int col = 2;
        //expected output
        int expectedRow = 4;
        //actual output
        int actualRow = Board.removeLastPlay(board,col);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void removeTest4() { //remove when highest piece is at row = 6
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };

        int col = 3;
        //expected output
        int expectedRow = 6;
        //actual output
        int actualRow = Board.removeLastPlay(board,col);
        //comparison
        assertEquals(expectedRow,actualRow);
    }

    @Test
    public void removeTest5() { //remove with an empty column
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };
        int col = 4;
        //expected output
        int expectedRow = -1;
        //actual output
        int actualRow = Board.removeLastPlay(board,col);
        //comparison
        assertEquals(expectedRow,actualRow);
    }


      /*
    full function tests below
     */

    @Test
    public void isFullBig() {
        //input
        int[][] board = {
                {Board.RED,Board.BLU,Board.BLU,Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.BLU,Board.RED,Board.RED,Board.RED,Board.BLU,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED}
        };
        //output
        boolean output = Board.full(board);
        //comparison
        assertTrue(output);

    }

    @Test
    public void isFullSmall() {
        //input
        int[][] board = {
                {Board.RED,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.BLU}};

        //output
        boolean output = Board.full(board);
        //comparison
        assertTrue(output);

    }

    @Test
    public void isNotFullBig() {
        //input
        int[][] board = { //one space left
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.BLU,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.BLU,Board.RED,Board.RED,Board.RED,Board.BLU,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED}
        };
        //output
        boolean output = Board.full(board);
        //comparison
        assertFalse(output);
    }

    @Test
    public void isNotFullSmall() {
        //input
        int[][] board = {
                {Board.RED,Board.RED,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.RED},
                {Board.RED,Board.RED,Board.EMP,Board.RED},
                {Board.BLU,Board.BLU,Board.EMP,Board.BLU}};

        //output
        boolean output = Board.full(board);
        //comparison
        assertFalse(output);

    }

    @Test
    public void isEmpty() {
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP}
        };
        //output
        boolean output = Board.full(board);
        //comparison
        assertFalse(output);

    }
    /*
    ---- WIN TESTS BELOW ----
     */

    /*
    Win in ROW below
     */

    @Test
    public void noWinInRow1() {
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int row = 2;
        int piece = Board.RED;
        int length = 4;
        // expected false
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertFalse(output);
    }

    @Test
    public void noWinInRow2() {
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int row = 1;
        int piece = Board.BLU;
        int length = 4;
        // expected false
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertFalse(output);

    }
    @Test
    public void noWinInRow3() {
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED,Board.BLU}
        };
        int row = 2;
        int piece = Board.BLU;
        int length = 4;
        // expected false
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertFalse(output);

    }

    @Test
    public void winInRow1() {
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int row = 1;
        int piece = Board.BLU;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertTrue(output);

    }


    @Test
    public void winInRow2() {
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED,Board.BLU}
        };
        int row = 3;
        int piece = Board.RED;
        int length = 7;
        // expected true
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertTrue(output);

    }
    @Test
    public void winInRow3() {
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.BLU,Board.RED,Board.BLU}
        };
        int row = 3;
        int piece = Board.RED;
        int length = 4;
        // expected true
        // output
        boolean output = Board.winInRow(board,row,piece,length);
        //comparison
        assertTrue(output);

    }

    /*
    Win in Column Tests below
     */

    @Test
    public void noWinInColumn1() { //no win for red in current column but win in different column
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int column = 2;
        int piece = Board.RED;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertFalse(output);
    }

    @Test
    public void noWinInColumn2() { //no win for blue in current column, win for red in column
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int column = 3;
        int piece = Board.BLU;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void noWinInColumn3() { //no perpendicular piece for blue to win in column
        //input
        int[][] board = {
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.BLU}
        };
        int column = 0;
        int piece = Board.BLU;
        int length = 6;
        // expected false
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertFalse(output);
    }

    @Test
    public void winInColumn1() { //red wins in end column with current length
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED},
                {Board.RED,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.BLU,Board.RED,Board.RED}};
        int column = 3;
        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertTrue(output);
    }

    @Test
    public void winInColumn2() { //blue wins in rightmost column with current length
        //input
        int[][] board = {
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.BLU}
        };
        int column = 0;
        int piece = Board.BLU;
        int length = 5;
        // expected true
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertTrue(output);
    }

    @Test
    public void winInColumn3() {//red wins in column of index 1, with current length
        //input
        int[][] board = {
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.RED},
                {Board.BLU,Board.RED,Board.RED,Board.BLU}
        };
        int column = 1;
        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInColumn(board,column,piece,length);
        //comparison
        assertTrue(output);
    }

    /*
    Win in backslash tests below
     */
    @Test
    public void noWinInBackslash1() { //no backslashes for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.RED,Board.BLU},
                {Board.EMP,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void noWinInBackslash2() { //no perpendicular pieces for reds backslash
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.RED,Board.EMP,Board.BLU},
                {Board.EMP,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void noWinInBackslash3() { //no win for blue, yes win for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.RED,Board.EMP,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.BLU;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void winInBackslash1() { //win for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.RED,Board.EMP,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertTrue(output);
    }
    @Test
    public void winInBackslash2() { //2 perpendiculars for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.RED,Board.EMP},
                {Board.EMP,Board.RED,Board.BLU,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertTrue(output);
    }
    @Test
    public void winInBackslash3() { //many red diagonal wins
        //input
        int[][] board = {
                {Board.RED,Board.BLU,Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.RED,Board.BLU,Board.RED,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED},
        };

        int piece = Board.RED;
        int length = 5;
        // expected true
        // output
        boolean output = Board.winInDiagonalBackslash(board,piece,length);
        //comparison
        assertTrue(output);
    }
    /*
    Win in forwardSlash tests below
     */
    @Test
    public void noWinInForwardSlash1() { //no perpendicular pieces for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.RED,Board.BLU},
                {Board.EMP,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void noWinInForwardSlash2() { //forward slash for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.RED,Board.EMP,Board.BLU},
                {Board.EMP,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void noWinInForwardSlash3() { //no win for blue, yes win for red
        //input
        int[][] board = {
                {Board.EMP,Board.RED,Board.EMP,Board.EMP},
                {Board.EMP,Board.BLU,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.RED,Board.BLU},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.BLU;
        int length = 3;
        // expected false
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertFalse(output);
    }
    @Test
    public void winInForwardSlash1() { //win for red
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.BLU,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.RED,Board.RED},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertTrue(output);
    }
    @Test
    public void winInForwardSlash2() { //2 perpendiculars for red
        //input
        int[][] board = {
                {Board.EMP,Board.RED,Board.EMP,Board.EMP},
                {Board.EMP,Board.BLU,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.BLU,Board.RED},
                {Board.RED,Board.BLU,Board.BLU,Board.RED}
        };

        int piece = Board.RED;
        int length = 3;
        // expected true
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertTrue(output);
    }
    @Test
    public void winInForwardSlash3() { //many red diagonal wins
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,Board.RED,Board.EMP},
                {Board.EMP,Board.EMP,Board.EMP,Board.RED,Board.BLU,Board.RED},
                {Board.RED,Board.EMP,Board.RED,Board.BLU,Board.RED,Board.RED},
                {Board.BLU,Board.RED,Board.BLU,Board.BLU,Board.BLU,Board.BLU},
                {Board.RED,Board.BLU,Board.RED,Board.RED,Board.BLU,Board.BLU},
        };

        int piece = Board.RED;
        int length = 4;
        // expected true
        // output
        boolean output = Board.winInDiagonalForwardSlash(board,piece,length);
        //comparison
        assertTrue(output);
    }

    @Test
    public void noAvailableHintTest1() { //no winning plays for red
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},
        };
        int piece = Board.RED;
        int length = 5;
        //expected output
        int[] expected = {-1,-1};
        //actual output
        int[] actual = Board.hint(board,piece,length);
        //comparison
        assertArrayEquals(expected,actual);
    }

    @Test
    public void noAvailableHintTest2() { //empty board
        //input
        int[][] board = {
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,},
                {Board.EMP,Board.EMP,Board.EMP,Board.EMP,},
        };
        int piece = Board.RED;
        int length = 3;
        //expected output
        int[] expected = {-1,-1};
        //actual output
        int[] actual = Board.hint(board,piece,length);
        //comparison
        assertArrayEquals(expected,actual);
    }

    @Test
    public void HintTest1() { //winning perpendicular piece for red
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.EMP},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.EMP},

        };
        int piece = Board.RED;
        int length = 4;
        //expected output
        int[] expected = {5,3};
        //actual output
        int[] actual = Board.hint(board,piece,length);
        //comparison
        assertArrayEquals(expected,actual);
    }

    @Test
    public void HintTest2() { //winning length piece for blue
        //input
        int[][] board = {
                {Board.RED,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.EMP,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.EMP,Board.EMP,Board.EMP},
                {Board.BLU,Board.RED,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.BLU,Board.BLU,Board.EMP,Board.EMP},
                {Board.RED,Board.RED,Board.RED,Board.RED,Board.BLU},
                {Board.BLU,Board.RED,Board.RED,Board.BLU,Board.RED},
        };
        int piece = Board.BLU;
        int length = 5;
        //expected output
        int[] expected = {5,3};
        //actual output
        int[] actual = Board.hint(board,piece,length);
        //comparison
        assertArrayEquals(expected,actual);
    }

    @Test
    public void HintTest3() { //horizontal win for red hint
        //input
        int[][] board = {
                {Board.RED, Board.EMP, Board.EMP, Board.EMP},
                {Board.BLU, Board.BLU, Board.EMP, Board.EMP},
                {Board.RED, Board.RED, Board.EMP, Board.RED},
                {Board.BLU, Board.BLU, Board.RED, Board.BLU}};
        int piece = Board.RED;
        int length = 3;
        //expected output
        int[] expected = {2, 2};
        //actual output
        int[] actual = Board.hint(board, piece, length);
        //comparison
        assertArrayEquals(expected, actual);
    }

}

