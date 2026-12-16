package leetcode.math_bits.lc_2162_minimum_cost_to_set_cooking_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2162_MinimumCostToSetCookingTime}.
 * Problem: Minimum Cost to Set Cooking Time - https://leetcode.com/problems/minimum-cost-to-set-cooking-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2162_MinimumCostToSetCookingTimeTest {

    private final Solution2162_MinimumCostToSetCookingTime solution = new Solution2162_MinimumCostToSetCookingTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startAt = 1, moveCost = 2, pushCost = 1, targetSeconds = 600
        // Output: 6
        int startAt = 1;
        int moveCost = 2;
        int pushCost = 1;
        int targetSeconds = 600;
        int expected = 6;

        int actual = solution.minCostSetTime(startAt, moveCost, pushCost, targetSeconds);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startAt = 0, moveCost = 1, pushCost = 2, targetSeconds = 76
        // Output: 6
        int startAt = 0;
        int moveCost = 1;
        int pushCost = 2;
        int targetSeconds = 76;
        int expected = 6;

        int actual = solution.minCostSetTime(startAt, moveCost, pushCost, targetSeconds);

        assertEquals(expected, actual);
    }
}
