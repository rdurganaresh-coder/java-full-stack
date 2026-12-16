package leetcode.arrays.lc_3000_maximum_area_of_longest_diagonal_rectangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1}.
 * Problem: Maximum Area of Longest Diagonal Rectangle - https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1Test {

    private final Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1 solution = new Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dimensions = [[9,3],[8,6]]
        // Output: 48
        int[][] dimensions = new int[][]{{9, 3}, {8, 6}};
        int expected = 48;

        int actual = solution.areaOfMaxDiagonal(dimensions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dimensions = [[3,4],[4,3]]
        // Output: 12
        int[][] dimensions = new int[][]{{3, 4}, {4, 3}};
        int expected = 12;

        int actual = solution.areaOfMaxDiagonal(dimensions);

        assertEquals(expected, actual);
    }
}
