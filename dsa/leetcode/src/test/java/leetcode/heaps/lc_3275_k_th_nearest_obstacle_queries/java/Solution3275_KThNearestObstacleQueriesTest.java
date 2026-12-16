package leetcode.heaps.lc_3275_k_th_nearest_obstacle_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3275_KThNearestObstacleQueries}.
 * Problem: K-th Nearest Obstacle Queries - https://leetcode.com/problems/k-th-nearest-obstacle-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3275_KThNearestObstacleQueriesTest {

    private final Solution3275_KThNearestObstacleQueries solution = new Solution3275_KThNearestObstacleQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [[1,2],[3,4],[2,3],[-3,0]], k = 2
        // Output: [-1,7,5,3]
        int[][] queries = new int[][]{{1, 2}, {3, 4}, {2, 3}, {-3, 0}};
        int k = 2;
        int[] expected = new int[]{-1, 7, 5, 3};

        int[] actual = solution.resultsArray(queries, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [[5,5],[4,4],[3,3]], k = 1
        // Output: [10,8,6]
        int[][] queries = new int[][]{{5, 5}, {4, 4}, {3, 3}};
        int k = 1;
        int[] expected = new int[]{10, 8, 6};

        int[] actual = solution.resultsArray(queries, k);

        assertArrayEquals(expected, actual);
    }
}
