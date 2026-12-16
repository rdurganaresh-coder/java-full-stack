package leetcode.dp.lc_1595_minimum_cost_to_connect_two_groups_of_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1595_MinimumCostToConnectTwoGroupsOfPoints}.
 * Problem: Minimum Cost to Connect Two Groups of Points - https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1595_MinimumCostToConnectTwoGroupsOfPointsTest {

    private final Solution1595_MinimumCostToConnectTwoGroupsOfPoints solution = new Solution1595_MinimumCostToConnectTwoGroupsOfPoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [[15, 96], [36, 2]]
        // Output: 17
        List<List<Integer>> cost = new ArrayList<>(List.of(List.of(15, 96), List.of(36, 2)));
        int expected = 17;

        int actual = solution.connectTwoGroups(cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [[1, 3, 5], [4, 1, 1], [1, 5, 3]]
        // Output: 4
        List<List<Integer>> cost = new ArrayList<>(List.of(List.of(1, 3, 5), List.of(4, 1, 1), List.of(1, 5, 3)));
        int expected = 4;

        int actual = solution.connectTwoGroups(cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  cost = [[2, 5, 1], [3, 4, 7], [8, 1, 2], [6, 2, 4], [3, 8, 8]]
        // Output: 10
        List<List<Integer>> cost = new ArrayList<>(List.of(List.of(2, 5, 1), List.of(3, 4, 7), List.of(8, 1, 2), List.of(6, 2, 4), List.of(3, 8, 8)));
        int expected = 10;

        int actual = solution.connectTwoGroups(cost);

        assertEquals(expected, actual);
    }
}
