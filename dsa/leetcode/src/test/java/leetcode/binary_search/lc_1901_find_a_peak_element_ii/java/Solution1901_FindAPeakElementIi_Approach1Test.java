package leetcode.binary_search.lc_1901_find_a_peak_element_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1901_FindAPeakElementIi_Approach1}.
 * Problem: Find a Peak Element II - https://leetcode.com/problems/find-a-peak-element-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1901_FindAPeakElementIi_Approach1Test {

    private final Solution1901_FindAPeakElementIi_Approach1 solution = new Solution1901_FindAPeakElementIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,4],[3,2]]
        // Output: [0,1]
        int[][] mat = new int[][]{{1, 4}, {3, 2}};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.findPeakGrid(mat);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[10,20,15],[21,30,14],[7,16,32]]
        // Output: [1,1]
        int[][] mat = new int[][]{{10, 20, 15}, {21, 30, 14}, {7, 16, 32}};
        int[] expected = new int[]{1, 1};

        int[] actual = solution.findPeakGrid(mat);

        assertArrayEquals(expected, actual);
    }
}
