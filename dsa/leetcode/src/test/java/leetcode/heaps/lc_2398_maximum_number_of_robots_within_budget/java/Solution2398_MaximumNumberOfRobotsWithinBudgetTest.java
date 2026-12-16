package leetcode.heaps.lc_2398_maximum_number_of_robots_within_budget.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2398_MaximumNumberOfRobotsWithinBudget}.
 * Problem: Maximum Number of Robots Within Budget - https://leetcode.com/problems/maximum-number-of-robots-within-budget/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2398_MaximumNumberOfRobotsWithinBudgetTest {

    private final Solution2398_MaximumNumberOfRobotsWithinBudget solution = new Solution2398_MaximumNumberOfRobotsWithinBudget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  chargeTimes = [3,6,1,3,4], runningCosts = [2,1,3,4,5], budget = 25
        // Output: 3
        int[] chargeTimes = new int[]{3, 6, 1, 3, 4};
        int[] runningCosts = new int[]{2, 1, 3, 4, 5};
        long budget = 25L;
        int expected = 3;

        int actual = solution.maximumRobots(chargeTimes, runningCosts, budget);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  chargeTimes = [11,12,19], runningCosts = [10,8,7], budget = 19
        // Output: 0
        int[] chargeTimes = new int[]{11, 12, 19};
        int[] runningCosts = new int[]{10, 8, 7};
        long budget = 19L;
        int expected = 0;

        int actual = solution.maximumRobots(chargeTimes, runningCosts, budget);

        assertEquals(expected, actual);
    }
}
