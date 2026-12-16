package leetcode.trees.lc_3380_maximum_area_rectangle_with_point_constraints_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3380_MaximumAreaRectangleWithPointConstraintsI}.
 * Problem: Maximum Area Rectangle With Point Constraints I - https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3380_MaximumAreaRectangleWithPointConstraintsITest {

    private final Solution3380_MaximumAreaRectangleWithPointConstraintsI solution = new Solution3380_MaximumAreaRectangleWithPointConstraintsI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[1,3],[3,1],[3,3]]
        // Output: 4
        int[][] points = new int[][]{{1, 1}, {1, 3}, {3, 1}, {3, 3}};
        int expected = 4;

        int actual = solution.maxRectangleArea(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
        // Output: -1
        int[][] points = new int[][]{{1, 1}, {1, 3}, {3, 1}, {3, 3}, {2, 2}};
        int expected = -1;

        int actual = solution.maxRectangleArea(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[1,1],[1,3],[3,1],[3,3],[1,2],[3,2]]
        // Output: 2
        int[][] points = new int[][]{{1, 1}, {1, 3}, {3, 1}, {3, 3}, {1, 2}, {3, 2}};
        int expected = 2;

        int actual = solution.maxRectangleArea(points);

        assertEquals(expected, actual);
    }
}
