package leetcode.binary_search.lc_1351_count_negative_numbers_in_a_sorted_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1351_CountNegativeNumbersInASortedMatrix}.
 * Problem: Count Negative Numbers in a Sorted Matrix - https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1351_CountNegativeNumbersInASortedMatrixTest {

    private final Solution1351_CountNegativeNumbersInASortedMatrix solution = new Solution1351_CountNegativeNumbersInASortedMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
        // Output: 8
        int[][] grid = new int[][]{{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};
        int expected = 8;

        int actual = solution.countNegatives(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,2],[1,0]]
        // Output: 0
        int[][] grid = new int[][]{{3, 2}, {1, 0}};
        int expected = 0;

        int actual = solution.countNegatives(grid);

        assertEquals(expected, actual);
    }
}
