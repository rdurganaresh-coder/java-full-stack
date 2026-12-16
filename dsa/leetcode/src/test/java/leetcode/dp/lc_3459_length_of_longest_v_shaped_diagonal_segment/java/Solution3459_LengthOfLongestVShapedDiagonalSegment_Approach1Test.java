package leetcode.dp.lc_3459_length_of_longest_v_shaped_diagonal_segment.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1}.
 * Problem: Length of Longest V-Shaped Diagonal Segment - https://leetcode.com/problems/length-of-longest-v-shaped-diagonal-segment/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1Test {

    private final Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1 solution = new Solution3459_LengthOfLongestVShapedDiagonalSegment_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,2,1,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]
        // Output: 5
        int[][] grid = new int[][]{{2, 2, 1, 2, 2}, {2, 0, 2, 2, 0}, {2, 0, 1, 1, 0}, {1, 0, 2, 2, 2}, {2, 0, 0, 2, 2}};
        int expected = 5;

        int actual = solution.lenOfVDiagonal(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[2,2,2,2,2],[2,0,2,2,0],[2,0,1,1,0],[1,0,2,2,2],[2,0,0,2,2]]
        // Output: 4
        int[][] grid = new int[][]{{2, 2, 2, 2, 2}, {2, 0, 2, 2, 0}, {2, 0, 1, 1, 0}, {1, 0, 2, 2, 2}, {2, 0, 0, 2, 2}};
        int expected = 4;

        int actual = solution.lenOfVDiagonal(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2,2,2,2],[2,2,2,2,0],[2,0,0,0,0],[0,0,2,2,2],[2,0,0,2,0]]
        // Output: 5
        int[][] grid = new int[][]{{1, 2, 2, 2, 2}, {2, 2, 2, 2, 0}, {2, 0, 0, 0, 0}, {0, 0, 2, 2, 2}, {2, 0, 0, 2, 0}};
        int expected = 5;

        int actual = solution.lenOfVDiagonal(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  grid = [[1]]
        // Output: 1
        int[][] grid = new int[][]{{1}};
        int expected = 1;

        int actual = solution.lenOfVDiagonal(grid);

        assertEquals(expected, actual);
    }
}
