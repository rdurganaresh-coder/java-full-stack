package leetcode.graphs.lc_2662_minimum_cost_of_a_path_with_special_roads.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2662_MinimumCostOfAPathWithSpecialRoads}.
 * Problem: Minimum Cost of a Path With Special Roads - https://leetcode.com/problems/minimum-cost-of-a-path-with-special-roads/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2662_MinimumCostOfAPathWithSpecialRoadsTest {

    private final Solution2662_MinimumCostOfAPathWithSpecialRoads solution = new Solution2662_MinimumCostOfAPathWithSpecialRoads();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = [1,1], target = [4,5], specialRoads = [[1,2,3,3,2],[3,4,4,5,1]]
        // Output: 5
        int[] start = new int[]{1, 1};
        int[] target = new int[]{4, 5};
        int[][] specialRoads = new int[][]{{1, 2, 3, 3, 2}, {3, 4, 4, 5, 1}};
        int expected = 5;

        int actual = solution.minimumCost(start, target, specialRoads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = [3,2], target = [5,7], specialRoads = [[5,7,3,2,1],[3,2,3,4,4],[3,3,5,5,5],[3,4,5,6,6]]
        // Output: 7
        int[] start = new int[]{3, 2};
        int[] target = new int[]{5, 7};
        int[][] specialRoads = new int[][]{{5, 7, 3, 2, 1}, {3, 2, 3, 4, 4}, {3, 3, 5, 5, 5}, {3, 4, 5, 6, 6}};
        int expected = 7;

        int actual = solution.minimumCost(start, target, specialRoads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  start = [1,1], target = [10,4], specialRoads = [[4,2,1,1,3],[1,2,7,4,4],[10,3,6,1,2],[6,1,1,2,3]]
        // Output: 8
        int[] start = new int[]{1, 1};
        int[] target = new int[]{10, 4};
        int[][] specialRoads = new int[][]{{4, 2, 1, 1, 3}, {1, 2, 7, 4, 4}, {10, 3, 6, 1, 2}, {6, 1, 1, 2, 3}};
        int expected = 8;

        int actual = solution.minimumCost(start, target, specialRoads);

        assertEquals(expected, actual);
    }
}
