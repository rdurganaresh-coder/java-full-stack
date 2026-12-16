package leetcode.dp.lc_0688_knight_probability_in_chessboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0688_KnightProbabilityInChessboard_Approach3}.
 * Problem: Knight Probability in Chessboard - https://leetcode.com/problems/knight-probability-in-chessboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0688_KnightProbabilityInChessboard_Approach3Test {

    private final Solution0688_KnightProbabilityInChessboard_Approach3 solution = new Solution0688_KnightProbabilityInChessboard_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 2, row = 0, column = 0
        // Output: 0.06250
        int n = 3;
        int k = 2;
        int row = 0;
        int column = 0;
        double expected = 0.0625;

        double actual = solution.knightProbability(n, k, row, column);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 0, row = 0, column = 0
        // Output: 1.00000
        int n = 1;
        int k = 0;
        int row = 0;
        int column = 0;
        double expected = 1.0;

        double actual = solution.knightProbability(n, k, row, column);

        assertEquals(expected, actual, 1e-5);
    }
}
