package leetcode.dp.lc_0514_freedom_trail.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0514_FreedomTrail_Approach2}.
 * Problem: Freedom Trail - https://leetcode.com/problems/freedom-trail/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0514_FreedomTrail_Approach2Test {

    private final Solution0514_FreedomTrail_Approach2 solution = new Solution0514_FreedomTrail_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ring = "godding", key = "gd"
        // Output: 4
        String ring = "godding";
        String key = "gd";
        int expected = 4;

        int actual = solution.findRotateSteps(ring, key);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ring = "godding", key = "godding"
        // Output: 13
        String ring = "godding";
        String key = "godding";
        int expected = 13;

        int actual = solution.findRotateSteps(ring, key);

        assertEquals(expected, actual);
    }
}
