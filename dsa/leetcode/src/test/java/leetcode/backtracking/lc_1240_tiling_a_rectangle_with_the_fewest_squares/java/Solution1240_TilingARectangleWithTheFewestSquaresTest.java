package leetcode.backtracking.lc_1240_tiling_a_rectangle_with_the_fewest_squares.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1240_TilingARectangleWithTheFewestSquares}.
 * Problem: Tiling a Rectangle with the Fewest Squares - https://leetcode.com/problems/tiling-a-rectangle-with-the-fewest-squares/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1240_TilingARectangleWithTheFewestSquaresTest {

    private final Solution1240_TilingARectangleWithTheFewestSquares solution = new Solution1240_TilingARectangleWithTheFewestSquares();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, m = 3
        // Output: 3
        int n = 2;
        int m = 3;
        int expected = 3;

        int actual = solution.tilingRectangle(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, m = 8
        // Output: 5
        int n = 5;
        int m = 8;
        int expected = 5;

        int actual = solution.tilingRectangle(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 11, m = 13
        // Output: 6
        int n = 11;
        int m = 13;
        int expected = 6;

        int actual = solution.tilingRectangle(n, m);

        assertEquals(expected, actual);
    }
}
