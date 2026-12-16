package leetcode.arrays.lc_3531_count_covered_buildings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3531_CountCoveredBuildings_Approach3}.
 * Problem: Count Covered Buildings - https://leetcode.com/problems/count-covered-buildings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3531_CountCoveredBuildings_Approach3Test {

    private final Solution3531_CountCoveredBuildings_Approach3 solution = new Solution3531_CountCoveredBuildings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, buildings = [[1,2],[2,2],[3,2],[2,1],[2,3]]
        // Output: 1
        int n = 3;
        int[][] buildings = new int[][]{{1, 2}, {2, 2}, {3, 2}, {2, 1}, {2, 3}};
        int expected = 1;

        int actual = solution.countCoveredBuildings(n, buildings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, buildings = [[1,1],[1,2],[2,1],[2,2]]
        // Output: 0
        int n = 3;
        int[][] buildings = new int[][]{{1, 1}, {1, 2}, {2, 1}, {2, 2}};
        int expected = 0;

        int actual = solution.countCoveredBuildings(n, buildings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, buildings = [[1,3],[3,2],[3,3],[3,5],[5,3]]
        // Output: 1
        int n = 5;
        int[][] buildings = new int[][]{{1, 3}, {3, 2}, {3, 3}, {3, 5}, {5, 3}};
        int expected = 1;

        int actual = solution.countCoveredBuildings(n, buildings);

        assertEquals(expected, actual);
    }
}
