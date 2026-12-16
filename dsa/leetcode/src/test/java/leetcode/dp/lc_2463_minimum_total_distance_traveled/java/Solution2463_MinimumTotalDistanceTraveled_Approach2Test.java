package leetcode.dp.lc_2463_minimum_total_distance_traveled.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2463_MinimumTotalDistanceTraveled_Approach2}.
 * Problem: Minimum Total Distance Traveled - https://leetcode.com/problems/minimum-total-distance-traveled/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2463_MinimumTotalDistanceTraveled_Approach2Test {

    private final Solution2463_MinimumTotalDistanceTraveled_Approach2 solution = new Solution2463_MinimumTotalDistanceTraveled_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  robot = [0,4,6], factory = [[2,2],[6,2]]
        // Output: 4
        List<Integer> robot = new ArrayList<>(List.of(0, 4, 6));
        int[][] factory = new int[][]{{2, 2}, {6, 2}};
        long expected = 4L;

        long actual = solution.minimumTotalDistance(robot, factory);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  robot = [1,-1], factory = [[-2,1],[2,1]]
        // Output: 2
        List<Integer> robot = new ArrayList<>(List.of(1, -1));
        int[][] factory = new int[][]{{-2, 1}, {2, 1}};
        long expected = 2L;

        long actual = solution.minimumTotalDistance(robot, factory);

        assertEquals(expected, actual);
    }
}
