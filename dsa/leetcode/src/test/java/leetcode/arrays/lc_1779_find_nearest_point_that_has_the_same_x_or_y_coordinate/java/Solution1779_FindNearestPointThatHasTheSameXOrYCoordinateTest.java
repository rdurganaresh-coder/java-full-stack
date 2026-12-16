package leetcode.arrays.lc_1779_find_nearest_point_that_has_the_same_x_or_y_coordinate.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate}.
 * Problem: Find Nearest Point That Has the Same X or Y Coordinate - https://leetcode.com/problems/find-nearest-point-that-has-the-same-x-or-y-coordinate/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1779_FindNearestPointThatHasTheSameXOrYCoordinateTest {

    private final Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate solution = new Solution1779_FindNearestPointThatHasTheSameXOrYCoordinate();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 3, y = 4, points = [[1,2],[3,1],[2,4],[2,3],[4,4]]
        // Output: 2
        int x = 3;
        int y = 4;
        int[][] points = new int[][]{{1, 2}, {3, 1}, {2, 4}, {2, 3}, {4, 4}};
        int expected = 2;

        int actual = solution.nearestValidPoint(x, y, points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 3, y = 4, points = [[3,4]]
        // Output: 0
        int x = 3;
        int y = 4;
        int[][] points = new int[][]{{3, 4}};
        int expected = 0;

        int actual = solution.nearestValidPoint(x, y, points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 3, y = 4, points = [[2,3]]
        // Output: -1
        int x = 3;
        int y = 4;
        int[][] points = new int[][]{{2, 3}};
        int expected = -1;

        int actual = solution.nearestValidPoint(x, y, points);

        assertEquals(expected, actual);
    }
}
