package leetcode.matrix.lc_1958_check_if_move_is_legal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1958_CheckIfMoveIsLegal_Approach2}.
 * Problem: Check if Move is Legal - https://leetcode.com/problems/check-if-move-is-legal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1958_CheckIfMoveIsLegal_Approach2Test {

    private final Solution1958_CheckIfMoveIsLegal_Approach2 solution = new Solution1958_CheckIfMoveIsLegal_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",".",".","."],["W","B","B",".","W","W","W","B"],[".",".",".","B",".",".",".","."],[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."]], rMove = 4, cMove = 3, color = "B"
        // Output: true
        char[][] board = new char[][]{{'.', '.', '.', 'B', '.', '.', '.', '.'}, {'.', '.', '.', 'W', '.', '.', '.', '.'}, {'.', '.', '.', 'W', '.', '.', '.', '.'}, {'.', '.', '.', 'W', '.', '.', '.', '.'}, {'W', 'B', 'B', '.', 'W', 'W', 'W', 'B'}, {'.', '.', '.', 'B', '.', '.', '.', '.'}, {'.', '.', '.', 'B', '.', '.', '.', '.'}, {'.', '.', '.', 'W', '.', '.', '.', '.'}};
        int rMove = 4;
        int cMove = 3;
        char color = 'B';
        boolean expected = true;

        boolean actual = solution.checkMove(board, rMove, cMove, color);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[".",".",".",".",".",".",".","."],[".","B",".",".","W",".",".","."],[".",".","W",".",".",".",".","."],[".",".",".","W","B",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".","B","W",".","."],[".",".",".",".",".",".","W","."],[".",".",".",".",".",".",".","B"]], rMove = 4, cMove = 4, color = "W"
        // Output: false
        char[][] board = new char[][]{{'.', '.', '.', '.', '.', '.', '.', '.'}, {'.', 'B', '.', '.', 'W', '.', '.', '.'}, {'.', '.', 'W', '.', '.', '.', '.', '.'}, {'.', '.', '.', 'W', 'B', '.', '.', '.'}, {'.', '.', '.', '.', '.', '.', '.', '.'}, {'.', '.', '.', '.', 'B', 'W', '.', '.'}, {'.', '.', '.', '.', '.', '.', 'W', '.'}, {'.', '.', '.', '.', '.', '.', '.', 'B'}};
        int rMove = 4;
        int cMove = 4;
        char color = 'W';
        boolean expected = false;

        boolean actual = solution.checkMove(board, rMove, cMove, color);

        assertEquals(expected, actual);
    }
}
