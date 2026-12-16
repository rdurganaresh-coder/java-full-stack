package leetcode.math_bits.lc_3047_find_the_largest_area_of_square_inside_two_rectangles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3}.
 * Problem: Find the Largest Area of Square Inside Two Rectangles - https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3Test {

    private final Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3 solution = new Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bottomLeft = [[1,1],[2,2],[3,1]], topRight = [[3,3],[4,4],[6,6]]
        // Output: 1
        int[][] bottom_left = new int[][]{{1, 1}, {2, 2}, {3, 1}};
        int[][] top_right = new int[][]{{3, 3}, {4, 4}, {6, 6}};
        long expected = 1L;

        long actual = solution.largestSquareArea(bottom_left, top_right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bottomLeft = [[1,1],[1,3],[1,5]], topRight = [[5,5],[5,7],[5,9]]
        // Output: 4
        int[][] bottom_left = new int[][]{{1, 1}, {1, 3}, {1, 5}};
        int[][] top_right = new int[][]{{5, 5}, {5, 7}, {5, 9}};
        long expected = 4L;

        long actual = solution.largestSquareArea(bottom_left, top_right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  bottomLeft = [[1,1],[2,2],[1,2]], topRight = [[3,3],[4,4],[3,4]]
        // Output: 1
        int[][] bottom_left = new int[][]{{1, 1}, {2, 2}, {1, 2}};
        int[][] top_right = new int[][]{{3, 3}, {4, 4}, {3, 4}};
        long expected = 1L;

        long actual = solution.largestSquareArea(bottom_left, top_right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  bottomLeft = [[1,1],[3,3],[3,1]], topRight = [[2,2],[4,4],[4,2]]
        // Output: 0
        int[][] bottom_left = new int[][]{{1, 1}, {3, 3}, {3, 1}};
        int[][] top_right = new int[][]{{2, 2}, {4, 4}, {4, 2}};
        long expected = 0L;

        long actual = solution.largestSquareArea(bottom_left, top_right);

        assertEquals(expected, actual);
    }
}
