package leetcode.math_bits.lc_0780_reaching_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0780_ReachingPoints}.
 * Problem: Reaching Points - https://leetcode.com/problems/reaching-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0780_ReachingPointsTest {

    private final Solution0780_ReachingPoints solution = new Solution0780_ReachingPoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sx = 1, sy = 1, tx = 3, ty = 5
        // Output: true
        int sx = 1;
        int sy = 1;
        int tx = 3;
        int ty = 5;
        boolean expected = true;

        boolean actual = solution.reachingPoints(sx, sy, tx, ty);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sx = 1, sy = 1, tx = 2, ty = 2
        // Output: false
        int sx = 1;
        int sy = 1;
        int tx = 2;
        int ty = 2;
        boolean expected = false;

        boolean actual = solution.reachingPoints(sx, sy, tx, ty);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sx = 1, sy = 1, tx = 1, ty = 1
        // Output: true
        int sx = 1;
        int sy = 1;
        int tx = 1;
        int ty = 1;
        boolean expected = true;

        boolean actual = solution.reachingPoints(sx, sy, tx, ty);

        assertEquals(expected, actual);
    }
}
