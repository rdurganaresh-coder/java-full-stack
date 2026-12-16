package leetcode.dp.lc_0070_climbing_stairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0070_ClimbingStairs_Approach2}.
 * Problem: Climbing Stairs - https://leetcode.com/problems/climbing-stairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0070_ClimbingStairs_Approach2Test {

    private final Solution0070_ClimbingStairs_Approach2 solution = new Solution0070_ClimbingStairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 2
        int n = 2;
        int expected = 2;

        int actual = solution.climbStairs(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.climbStairs(n);

        assertEquals(expected, actual);
    }
}
