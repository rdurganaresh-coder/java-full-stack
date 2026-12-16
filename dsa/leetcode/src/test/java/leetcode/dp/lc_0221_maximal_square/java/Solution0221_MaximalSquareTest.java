package leetcode.dp.lc_0221_maximal_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0221_MaximalSquare}.
 * Problem: Maximal Square - https://leetcode.com/problems/maximal-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0221_MaximalSquareTest {

    private final Solution0221_MaximalSquare solution = new Solution0221_MaximalSquare();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
        // Output: 4
        char[][] matrix = new char[][]{{'1', '0', '1', '0', '0'}, {'1', '0', '1', '1', '1'}, {'1', '1', '1', '1', '1'}, {'1', '0', '0', '1', '0'}};
        int expected = 4;

        int actual = solution.maximalSquare(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [["0","1"],["1","0"]]
        // Output: 1
        char[][] matrix = new char[][]{{'0', '1'}, {'1', '0'}};
        int expected = 1;

        int actual = solution.maximalSquare(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [["0"]]
        // Output: 0
        char[][] matrix = new char[][]{{'0'}};
        int expected = 0;

        int actual = solution.maximalSquare(matrix);

        assertEquals(expected, actual);
    }
}
