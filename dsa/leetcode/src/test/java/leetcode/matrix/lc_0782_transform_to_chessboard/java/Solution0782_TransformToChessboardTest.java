package leetcode.matrix.lc_0782_transform_to_chessboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0782_TransformToChessboard}.
 * Problem: Transform to Chessboard - https://leetcode.com/problems/transform-to-chessboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0782_TransformToChessboardTest {

    private final Solution0782_TransformToChessboard solution = new Solution0782_TransformToChessboard();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]]
        // Output: 2
        int[][] board = new int[][]{{0, 1, 1, 0}, {0, 1, 1, 0}, {1, 0, 0, 1}, {1, 0, 0, 1}};
        int expected = 2;

        int actual = solution.movesToChessboard(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[0,1],[1,0]]
        // Output: 0
        int[][] board = new int[][]{{0, 1}, {1, 0}};
        int expected = 0;

        int actual = solution.movesToChessboard(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = [[1,0],[1,0]]
        // Output: -1
        int[][] board = new int[][]{{1, 0}, {1, 0}};
        int expected = -1;

        int actual = solution.movesToChessboard(board);

        assertEquals(expected, actual);
    }
}
