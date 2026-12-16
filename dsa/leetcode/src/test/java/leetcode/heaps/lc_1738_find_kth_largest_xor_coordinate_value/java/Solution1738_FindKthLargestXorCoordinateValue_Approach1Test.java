package leetcode.heaps.lc_1738_find_kth_largest_xor_coordinate_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1738_FindKthLargestXorCoordinateValue_Approach1}.
 * Problem: Find Kth Largest XOR Coordinate Value - https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1738_FindKthLargestXorCoordinateValue_Approach1Test {

    private final Solution1738_FindKthLargestXorCoordinateValue_Approach1 solution = new Solution1738_FindKthLargestXorCoordinateValue_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[5,2],[1,6]], k = 1
        // Output: 7
        int[][] mat = new int[][]{{5, 2}, {1, 6}};
        int k = 1;
        int expected = 7;

        int actual = solution.kthLargestValue(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[5,2],[1,6]], k = 2
        // Output: 5
        int[][] mat = new int[][]{{5, 2}, {1, 6}};
        int k = 2;
        int expected = 5;

        int actual = solution.kthLargestValue(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[5,2],[1,6]], k = 3
        // Output: 4
        int[][] mat = new int[][]{{5, 2}, {1, 6}};
        int k = 3;
        int expected = 4;

        int actual = solution.kthLargestValue(mat, k);

        assertEquals(expected, actual);
    }
}
