package leetcode.heaps.lc_2285_maximum_total_importance_of_roads.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2285_MaximumTotalImportanceOfRoads}.
 * Problem: Maximum Total Importance of Roads - https://leetcode.com/problems/maximum-total-importance-of-roads/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2285_MaximumTotalImportanceOfRoadsTest {

    private final Solution2285_MaximumTotalImportanceOfRoads solution = new Solution2285_MaximumTotalImportanceOfRoads();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, roads = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
        // Output: 43
        int n = 5;
        int[][] roads = new int[][]{{0, 1}, {1, 2}, {2, 3}, {0, 2}, {1, 3}, {2, 4}};
        long expected = 43L;

        long actual = solution.maximumImportance(n, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, roads = [[0,3],[2,4],[1,3]]
        // Output: 20
        int n = 5;
        int[][] roads = new int[][]{{0, 3}, {2, 4}, {1, 3}};
        long expected = 20L;

        long actual = solution.maximumImportance(n, roads);

        assertEquals(expected, actual);
    }
}
