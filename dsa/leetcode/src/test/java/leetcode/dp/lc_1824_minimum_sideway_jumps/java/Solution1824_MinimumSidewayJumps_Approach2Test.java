package leetcode.dp.lc_1824_minimum_sideway_jumps.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1824_MinimumSidewayJumps_Approach2}.
 * Problem: Minimum Sideway Jumps - https://leetcode.com/problems/minimum-sideway-jumps/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1824_MinimumSidewayJumps_Approach2Test {

    private final Solution1824_MinimumSidewayJumps_Approach2 solution = new Solution1824_MinimumSidewayJumps_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  obstacles = [0,1,2,3,0]
        // Output: 2
        int[] obstacles = new int[]{0, 1, 2, 3, 0};
        int expected = 2;

        int actual = solution.minSideJumps(obstacles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  obstacles = [0,1,1,3,3,0]
        // Output: 0
        int[] obstacles = new int[]{0, 1, 1, 3, 3, 0};
        int expected = 0;

        int actual = solution.minSideJumps(obstacles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  obstacles = [0,2,1,0,3,0]
        // Output: 2
        int[] obstacles = new int[]{0, 2, 1, 0, 3, 0};
        int expected = 2;

        int actual = solution.minSideJumps(obstacles);

        assertEquals(expected, actual);
    }
}
