package leetcode.two_pointers.lc_1610_maximum_number_of_visible_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1610_MaximumNumberOfVisiblePoints}.
 * Problem: Maximum Number of Visible Points - https://leetcode.com/problems/maximum-number-of-visible-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1610_MaximumNumberOfVisiblePointsTest {

    private final Solution1610_MaximumNumberOfVisiblePoints solution = new Solution1610_MaximumNumberOfVisiblePoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[2,1],[2,2],[3,3]], angle = 90, location = [1,1]
        // Output: 3
        List<List<Integer>> points = new ArrayList<>(List.of(List.of(2, 1), List.of(2, 2), List.of(3, 3)));
        int angle = 90;
        List<Integer> location = new ArrayList<>(List.of(1, 1));
        int expected = 3;

        int actual = solution.visiblePoints(points, angle, location);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[2,1],[2,2],[3,4],[1,1]], angle = 90, location = [1,1]
        // Output: 4
        List<List<Integer>> points = new ArrayList<>(List.of(List.of(2, 1), List.of(2, 2), List.of(3, 4), List.of(1, 1)));
        int angle = 90;
        List<Integer> location = new ArrayList<>(List.of(1, 1));
        int expected = 4;

        int actual = solution.visiblePoints(points, angle, location);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[1,0],[2,1]], angle = 13, location = [1,1]
        // Output: 1
        List<List<Integer>> points = new ArrayList<>(List.of(List.of(1, 0), List.of(2, 1)));
        int angle = 13;
        List<Integer> location = new ArrayList<>(List.of(1, 1));
        int expected = 1;

        int actual = solution.visiblePoints(points, angle, location);

        assertEquals(expected, actual);
    }
}
