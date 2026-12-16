package leetcode.math_bits.lc_2001_number_of_pairs_of_interchangeable_rectangles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1}.
 * Problem: Number of Pairs of Interchangeable Rectangles - https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1Test {

    private final Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1 solution = new Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rectangles = [[4,8],[3,6],[10,20],[15,30]]
        // Output: 6
        int[][] rectangles = new int[][]{{4, 8}, {3, 6}, {10, 20}, {15, 30}};
        long expected = 6L;

        long actual = solution.interchangeableRectangles(rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rectangles = [[4,5],[7,8]]
        // Output: 0
        int[][] rectangles = new int[][]{{4, 5}, {7, 8}};
        long expected = 0L;

        long actual = solution.interchangeableRectangles(rectangles);

        assertEquals(expected, actual);
    }
}
