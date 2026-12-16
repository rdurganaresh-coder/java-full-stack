package leetcode.arrays.lc_1637_widest_vertical_area_between_two_points_containing_no_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1}.
 * Problem: Widest Vertical Area Between Two Points Containing No Points - https://leetcode.com/problems/widest-vertical-area-between-two-points-containing-no-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1Test {

    private final Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1 solution = new Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[8,7],[9,9],[7,4],[9,7]]
        // Output: 1
        int[][] points = new int[][]{{8, 7}, {9, 9}, {7, 4}, {9, 7}};
        int expected = 1;

        int actual = solution.maxWidthOfVerticalArea(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]
        // Output: 3
        int[][] points = new int[][]{{3, 1}, {9, 0}, {1, 0}, {1, 4}, {5, 3}, {8, 8}};
        int expected = 3;

        int actual = solution.maxWidthOfVerticalArea(points);

        assertEquals(expected, actual);
    }
}
