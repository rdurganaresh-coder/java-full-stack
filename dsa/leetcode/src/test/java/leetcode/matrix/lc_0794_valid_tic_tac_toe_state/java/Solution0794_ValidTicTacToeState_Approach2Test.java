package leetcode.matrix.lc_0794_valid_tic_tac_toe_state.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0794_ValidTicTacToeState_Approach2}.
 * Problem: Valid Tic-Tac-Toe State - https://leetcode.com/problems/valid-tic-tac-toe-state/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0794_ValidTicTacToeState_Approach2Test {

    private final Solution0794_ValidTicTacToeState_Approach2 solution = new Solution0794_ValidTicTacToeState_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = ["O  ","   ","   "]
        // Output: false
        String[] board = new String[]{"O  ", "   ", "   "};
        boolean expected = false;

        boolean actual = solution.validTicTacToe(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = ["XOX"," X ","   "]
        // Output: false
        String[] board = new String[]{"XOX", " X ", "   "};
        boolean expected = false;

        boolean actual = solution.validTicTacToe(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = ["XOX","O O","XOX"]
        // Output: true
        String[] board = new String[]{"XOX", "O O", "XOX"};
        boolean expected = true;

        boolean actual = solution.validTicTacToe(board);

        assertEquals(expected, actual);
    }
}
