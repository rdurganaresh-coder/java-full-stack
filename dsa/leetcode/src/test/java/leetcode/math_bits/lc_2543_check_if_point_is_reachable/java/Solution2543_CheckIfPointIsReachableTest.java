package leetcode.math_bits.lc_2543_check_if_point_is_reachable.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2543_CheckIfPointIsReachable}.
 * Problem: Check if Point Is Reachable - https://leetcode.com/problems/check-if-point-is-reachable/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2543_CheckIfPointIsReachableTest {

    private final Solution2543_CheckIfPointIsReachable solution = new Solution2543_CheckIfPointIsReachable();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  targetX = 6, targetY = 9
        // Output: false
        int targetX = 6;
        int targetY = 9;
        boolean expected = false;

        boolean actual = solution.isReachable(targetX, targetY);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  targetX = 4, targetY = 7
        // Output: true
        int targetX = 4;
        int targetY = 7;
        boolean expected = true;

        boolean actual = solution.isReachable(targetX, targetY);

        assertEquals(expected, actual);
    }
}
