package leetcode.dp.lc_2585_number_of_ways_to_earn_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2585_NumberOfWaysToEarnPoints}.
 * Problem: Number of Ways to Earn Points - https://leetcode.com/problems/number-of-ways-to-earn-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2585_NumberOfWaysToEarnPointsTest {

    private final Solution2585_NumberOfWaysToEarnPoints solution = new Solution2585_NumberOfWaysToEarnPoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 6, types = [[6,1],[3,2],[2,3]]
        // Output: 7
        int target = 6;
        int[][] types = new int[][]{{6, 1}, {3, 2}, {2, 3}};
        int expected = 7;

        int actual = solution.waysToReachTarget(target, types);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 5, types = [[50,1],[50,2],[50,5]]
        // Output: 4
        int target = 5;
        int[][] types = new int[][]{{50, 1}, {50, 2}, {50, 5}};
        int expected = 4;

        int actual = solution.waysToReachTarget(target, types);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = 18, types = [[6,1],[3,2],[2,3]]
        // Output: 1
        int target = 18;
        int[][] types = new int[][]{{6, 1}, {3, 2}, {2, 3}};
        int expected = 1;

        int actual = solution.waysToReachTarget(target, types);

        assertEquals(expected, actual);
    }
}
