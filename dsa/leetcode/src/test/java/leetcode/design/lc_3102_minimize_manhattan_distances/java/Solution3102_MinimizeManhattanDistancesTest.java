package leetcode.design.lc_3102_minimize_manhattan_distances.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3102_MinimizeManhattanDistances}.
 * Problem: Minimize Manhattan Distances - https://leetcode.com/problems/minimize-manhattan-distances/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3102_MinimizeManhattanDistancesTest {

    private final Solution3102_MinimizeManhattanDistances solution = new Solution3102_MinimizeManhattanDistances();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[3,10],[5,15],[10,2],[4,4]]
        // Output: 12
        int[][] points = new int[][]{{3, 10}, {5, 15}, {10, 2}, {4, 4}};
        int expected = 12;

        int actual = solution.minimumDistance(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[1,1],[1,1]]
        // Output: 0
        int[][] points = new int[][]{{1, 1}, {1, 1}, {1, 1}};
        int expected = 0;

        int actual = solution.minimumDistance(points);

        assertEquals(expected, actual);
    }
}
