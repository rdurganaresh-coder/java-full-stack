package leetcode.backtracking.lc_2056_number_of_valid_move_combinations_on_chessboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2056_NumberOfValidMoveCombinationsOnChessboard}.
 * Problem: Number of Valid Move Combinations On Chessboard - https://leetcode.com/problems/number-of-valid-move-combinations-on-chessboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2056_NumberOfValidMoveCombinationsOnChessboardTest {

    private final Solution2056_NumberOfValidMoveCombinationsOnChessboard solution = new Solution2056_NumberOfValidMoveCombinationsOnChessboard();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pieces = ["rook"], positions = [[1,1]]
        // Output: 15
        String[] pieces = new String[]{"rook"};
        int[][] positions = new int[][]{{1, 1}};
        int expected = 15;

        int actual = solution.countCombinations(pieces, positions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pieces = ["queen"], positions = [[1,1]]
        // Output: 22
        String[] pieces = new String[]{"queen"};
        int[][] positions = new int[][]{{1, 1}};
        int expected = 22;

        int actual = solution.countCombinations(pieces, positions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  pieces = ["bishop"], positions = [[4,3]]
        // Output: 12
        String[] pieces = new String[]{"bishop"};
        int[][] positions = new int[][]{{4, 3}};
        int expected = 12;

        int actual = solution.countCombinations(pieces, positions);

        assertEquals(expected, actual);
    }
}
