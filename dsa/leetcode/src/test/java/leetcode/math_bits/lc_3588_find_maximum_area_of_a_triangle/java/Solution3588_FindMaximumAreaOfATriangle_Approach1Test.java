package leetcode.math_bits.lc_3588_find_maximum_area_of_a_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3588_FindMaximumAreaOfATriangle_Approach1}.
 * Problem: Find Maximum Area of a Triangle - https://leetcode.com/problems/find-maximum-area-of-a-triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3588_FindMaximumAreaOfATriangle_Approach1Test {

    private final Solution3588_FindMaximumAreaOfATriangle_Approach1 solution = new Solution3588_FindMaximumAreaOfATriangle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coords = [[1,1],[1,2],[3,2],[3,3]]
        // Output: 2
        int[][] coords = new int[][]{{1, 1}, {1, 2}, {3, 2}, {3, 3}};
        long expected = 2L;

        long actual = solution.maxArea(coords);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coords = [[1,1],[2,2],[3,3]]
        // Output: -1
        int[][] coords = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        long expected = -1L;

        long actual = solution.maxArea(coords);

        assertEquals(expected, actual);
    }
}
