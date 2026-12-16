package leetcode.heaps.lc_1439_find_the_kth_smallest_sum_of_a_matrix_with_sorted_rows.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1}.
 * Problem: Find the Kth Smallest Sum of a Matrix With Sorted Rows - https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1Test {

    private final Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1 solution = new Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,3,11],[2,4,6]], k = 5
        // Output: 7
        int[][] mat = new int[][]{{1, 3, 11}, {2, 4, 6}};
        int k = 5;
        int expected = 7;

        int actual = solution.kthSmallest(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,3,11],[2,4,6]], k = 9
        // Output: 17
        int[][] mat = new int[][]{{1, 3, 11}, {2, 4, 6}};
        int k = 9;
        int expected = 17;

        int actual = solution.kthSmallest(mat, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[1,10,10],[1,4,5],[2,3,6]], k = 7
        // Output: 9
        int[][] mat = new int[][]{{1, 10, 10}, {1, 4, 5}, {2, 3, 6}};
        int k = 7;
        int expected = 9;

        int actual = solution.kthSmallest(mat, k);

        assertEquals(expected, actual);
    }
}
