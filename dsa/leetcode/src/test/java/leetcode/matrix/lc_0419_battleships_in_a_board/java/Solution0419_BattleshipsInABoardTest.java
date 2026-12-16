package leetcode.matrix.lc_0419_battleships_in_a_board.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0419_BattleshipsInABoard}.
 * Problem: Battleships in a Board - https://leetcode.com/problems/battleships-in-a-board/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0419_BattleshipsInABoardTest {

    private final Solution0419_BattleshipsInABoard solution = new Solution0419_BattleshipsInABoard();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [["X",".",".","X"],[".",".",".","X"],[".",".",".","X"]]
        // Output: 2
        char[][] board = new char[][]{{'X', '.', '.', 'X'}, {'.', '.', '.', 'X'}, {'.', '.', '.', 'X'}};
        int expected = 2;

        int actual = solution.countBattleships(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [["."]]
        // Output: 0
        char[][] board = new char[][]{{'.'}};
        int expected = 0;

        int actual = solution.countBattleships(board);

        assertEquals(expected, actual);
    }
}
