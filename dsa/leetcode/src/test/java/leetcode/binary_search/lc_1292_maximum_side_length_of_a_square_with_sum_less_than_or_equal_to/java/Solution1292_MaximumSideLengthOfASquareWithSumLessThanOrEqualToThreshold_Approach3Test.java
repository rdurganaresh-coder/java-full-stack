package leetcode.binary_search.lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3}.
 * Problem: Maximum Side Length of a Square with Sum Less than or Equal to Threshold - https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3Test {

    private final Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3 solution = new Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]], threshold = 4
        // Output: 2
        int[][] mat = new int[][]{{1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}};
        int threshold = 4;
        int expected = 2;

        int actual = solution.maxSideLength(mat, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2]], threshold = 1
        // Output: 0
        int[][] mat = new int[][]{{2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}};
        int threshold = 1;
        int expected = 0;

        int actual = solution.maxSideLength(mat, threshold);

        assertEquals(expected, actual);
    }
}
