package leetcode.matrix.lc_1275_find_winner_on_a_tic_tac_toe_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1275_FindWinnerOnATicTacToeGame_Approach1}.
 * Problem: Find Winner on a Tic Tac Toe Game - https://leetcode.com/problems/find-winner-on-a-tic-tac-toe-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1275_FindWinnerOnATicTacToeGame_Approach1Test {

    private final Solution1275_FindWinnerOnATicTacToeGame_Approach1 solution = new Solution1275_FindWinnerOnATicTacToeGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  moves = [[0,0],[2,0],[1,1],[2,1],[2,2]]
        // Output: "A"
        int[][] moves = new int[][]{{0, 0}, {2, 0}, {1, 1}, {2, 1}, {2, 2}};
        String expected = "A";

        String actual = solution.tictactoe(moves);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  moves = [[0,0],[1,1],[0,1],[0,2],[1,0],[2,0]]
        // Output: "B"
        int[][] moves = new int[][]{{0, 0}, {1, 1}, {0, 1}, {0, 2}, {1, 0}, {2, 0}};
        String expected = "B";

        String actual = solution.tictactoe(moves);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  moves = [[0,0],[1,1],[2,0],[1,0],[1,2],[2,1],[0,1],[0,2],[2,2]]
        // Output: "Draw"
        int[][] moves = new int[][]{{0, 0}, {1, 1}, {2, 0}, {1, 0}, {1, 2}, {2, 1}, {0, 1}, {0, 2}, {2, 2}};
        String expected = "Draw";

        String actual = solution.tictactoe(moves);

        assertEquals(expected, actual);
    }
}
