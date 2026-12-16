package leetcode.math_bits.lc_2481_minimum_cuts_to_divide_a_circle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2481_MinimumCutsToDivideACircle}.
 * Problem: Minimum Cuts to Divide a Circle - https://leetcode.com/problems/minimum-cuts-to-divide-a-circle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2481_MinimumCutsToDivideACircleTest {

    private final Solution2481_MinimumCutsToDivideACircle solution = new Solution2481_MinimumCutsToDivideACircle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 2
        int n = 4;
        int expected = 2;

        int actual = solution.numberOfCuts(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.numberOfCuts(n);

        assertEquals(expected, actual);
    }
}
