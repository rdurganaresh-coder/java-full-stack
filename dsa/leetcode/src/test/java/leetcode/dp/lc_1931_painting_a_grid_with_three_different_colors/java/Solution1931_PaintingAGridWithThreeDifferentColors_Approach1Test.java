package leetcode.dp.lc_1931_painting_a_grid_with_three_different_colors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1931_PaintingAGridWithThreeDifferentColors_Approach1}.
 * Problem: Painting a Grid With Three Different Colors - https://leetcode.com/problems/painting-a-grid-with-three-different-colors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1931_PaintingAGridWithThreeDifferentColors_Approach1Test {

    private final Solution1931_PaintingAGridWithThreeDifferentColors_Approach1 solution = new Solution1931_PaintingAGridWithThreeDifferentColors_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 1, n = 1
        // Output: 3
        int m = 1;
        int n = 1;
        int expected = 3;

        int actual = solution.colorTheGrid(m, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 1, n = 2
        // Output: 6
        int m = 1;
        int n = 2;
        int expected = 6;

        int actual = solution.colorTheGrid(m, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  m = 5, n = 5
        // Output: 580986
        int m = 5;
        int n = 5;
        int expected = 580986;

        int actual = solution.colorTheGrid(m, n);

        assertEquals(expected, actual);
    }
}
