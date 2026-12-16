package leetcode.matrix.lc_3127_make_a_square_with_the_same_color.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3127_MakeASquareWithTheSameColor}.
 * Problem: Make a Square with the Same Color - https://leetcode.com/problems/make-a-square-with-the-same-color/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3127_MakeASquareWithTheSameColorTest {

    private final Solution3127_MakeASquareWithTheSameColor solution = new Solution3127_MakeASquareWithTheSameColor();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [["B","W","B"],["B","W","W"],["B","W","B"]]
        // Output: true
        char[][] grid = new char[][]{{'B', 'W', 'B'}, {'B', 'W', 'W'}, {'B', 'W', 'B'}};
        boolean expected = true;

        boolean actual = solution.canMakeSquare(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [["B","W","B"],["W","B","W"],["B","W","B"]]
        // Output: false
        char[][] grid = new char[][]{{'B', 'W', 'B'}, {'W', 'B', 'W'}, {'B', 'W', 'B'}};
        boolean expected = false;

        boolean actual = solution.canMakeSquare(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [["B","W","B"],["B","W","W"],["B","W","W"]]
        // Output: true
        char[][] grid = new char[][]{{'B', 'W', 'B'}, {'B', 'W', 'W'}, {'B', 'W', 'W'}};
        boolean expected = true;

        boolean actual = solution.canMakeSquare(grid);

        assertEquals(expected, actual);
    }
}
