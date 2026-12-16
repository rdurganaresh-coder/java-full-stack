package leetcode.dp.lc_0085_maximal_rectangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0085_MaximalRectangle_Approach3}.
 * Problem: Maximal Rectangle - https://leetcode.com/problems/maximal-rectangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0085_MaximalRectangle_Approach3Test {

    private final Solution0085_MaximalRectangle_Approach3 solution = new Solution0085_MaximalRectangle_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
        // Output: 6
        char[][] matrix = new char[][]{{'1', '0', '1', '0', '0'}, {'1', '0', '1', '1', '1'}, {'1', '1', '1', '1', '1'}, {'1', '0', '0', '1', '0'}};
        int expected = 6;

        int actual = solution.maximalRectangle(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [["0"]]
        // Output: 0
        char[][] matrix = new char[][]{{'0'}};
        int expected = 0;

        int actual = solution.maximalRectangle(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [["1"]]
        // Output: 1
        char[][] matrix = new char[][]{{'1'}};
        int expected = 1;

        int actual = solution.maximalRectangle(matrix);

        assertEquals(expected, actual);
    }
}
