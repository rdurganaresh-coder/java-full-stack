package leetcode.matrix.lc_2661_first_completely_painted_row_or_column.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3}.
 * Problem: First Completely Painted Row or Column - https://leetcode.com/problems/first-completely-painted-row-or-column/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3Test {

    private final Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3 solution = new Solution2661_FirstCompletelyPaintedRowOrColumn_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,3,4,2], mat = [[1,4],[2,3]]
        // Output: 2
        int[] arr = new int[]{1, 3, 4, 2};
        int[][] mat = new int[][]{{1, 4}, {2, 3}};
        int expected = 2;

        int actual = solution.firstCompleteIndex(arr, mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,8,7,4,1,3,5,6,9], mat = [[3,2,5],[1,4,6],[8,7,9]]
        // Output: 3
        int[] arr = new int[]{2, 8, 7, 4, 1, 3, 5, 6, 9};
        int[][] mat = new int[][]{{3, 2, 5}, {1, 4, 6}, {8, 7, 9}};
        int expected = 3;

        int actual = solution.firstCompleteIndex(arr, mat);

        assertEquals(expected, actual);
    }
}
