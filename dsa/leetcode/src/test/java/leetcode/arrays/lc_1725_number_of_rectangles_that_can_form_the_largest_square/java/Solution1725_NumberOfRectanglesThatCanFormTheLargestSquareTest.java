package leetcode.arrays.lc_1725_number_of_rectangles_that_can_form_the_largest_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare}.
 * Problem: Number Of Rectangles That Can Form The Largest Square - https://leetcode.com/problems/number-of-rectangles-that-can-form-the-largest-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1725_NumberOfRectanglesThatCanFormTheLargestSquareTest {

    private final Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare solution = new Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rectangles = [[5,8],[3,9],[5,12],[16,5]]
        // Output: 3
        int[][] rectangles = new int[][]{{5, 8}, {3, 9}, {5, 12}, {16, 5}};
        int expected = 3;

        int actual = solution.countGoodRectangles(rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rectangles = [[2,3],[3,7],[4,3],[3,7]]
        // Output: 3
        int[][] rectangles = new int[][]{{2, 3}, {3, 7}, {4, 3}, {3, 7}};
        int expected = 3;

        int actual = solution.countGoodRectangles(rectangles);

        assertEquals(expected, actual);
    }
}
