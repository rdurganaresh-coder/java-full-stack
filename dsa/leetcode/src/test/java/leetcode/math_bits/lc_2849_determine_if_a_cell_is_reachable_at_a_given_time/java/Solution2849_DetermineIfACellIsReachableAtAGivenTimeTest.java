package leetcode.math_bits.lc_2849_determine_if_a_cell_is_reachable_at_a_given_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2849_DetermineIfACellIsReachableAtAGivenTime}.
 * Problem: Determine if a Cell Is Reachable at a Given Time - https://leetcode.com/problems/determine-if-a-cell-is-reachable-at-a-given-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2849_DetermineIfACellIsReachableAtAGivenTimeTest {

    private final Solution2849_DetermineIfACellIsReachableAtAGivenTime solution = new Solution2849_DetermineIfACellIsReachableAtAGivenTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sx = 2, sy = 4, fx = 7, fy = 7, t = 6
        // Output: true
        int sx = 2;
        int sy = 4;
        int fx = 7;
        int fy = 7;
        int t = 6;
        boolean expected = true;

        boolean actual = solution.isReachableAtTime(sx, sy, fx, fy, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sx = 3, sy = 1, fx = 7, fy = 3, t = 3
        // Output: false
        int sx = 3;
        int sy = 1;
        int fx = 7;
        int fy = 3;
        int t = 3;
        boolean expected = false;

        boolean actual = solution.isReachableAtTime(sx, sy, fx, fy, t);

        assertEquals(expected, actual);
    }
}
