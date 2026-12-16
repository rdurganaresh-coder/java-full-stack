package leetcode.dp.lc_0279_perfect_squares.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0279_PerfectSquares}.
 * Problem: Perfect Squares - https://leetcode.com/problems/perfect-squares/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0279_PerfectSquaresTest {

    private final Solution0279_PerfectSquares solution = new Solution0279_PerfectSquares();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12
        // Output: 3
        int n = 12;
        int expected = 3;

        int actual = solution.numSquares(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 13
        // Output: 2
        int n = 13;
        int expected = 2;

        int actual = solution.numSquares(n);

        assertEquals(expected, actual);
    }
}
