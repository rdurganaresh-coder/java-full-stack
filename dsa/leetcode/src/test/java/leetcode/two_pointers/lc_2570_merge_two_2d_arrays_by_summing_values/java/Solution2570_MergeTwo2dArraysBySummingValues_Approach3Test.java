package leetcode.two_pointers.lc_2570_merge_two_2d_arrays_by_summing_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2570_MergeTwo2dArraysBySummingValues_Approach3}.
 * Problem: Merge Two 2D Arrays by Summing Values - https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2570_MergeTwo2dArraysBySummingValues_Approach3Test {

    private final Solution2570_MergeTwo2dArraysBySummingValues_Approach3 solution = new Solution2570_MergeTwo2dArraysBySummingValues_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [[1,2],[2,3],[4,5]], nums2 = [[1,4],[3,2],[4,1]]
        // Output: [[1,6],[2,3],[3,2],[4,6]]
        int[][] nums1 = new int[][]{{1, 2}, {2, 3}, {4, 5}};
        int[][] nums2 = new int[][]{{1, 4}, {3, 2}, {4, 1}};
        int[][] expected = new int[][]{{1, 6}, {2, 3}, {3, 2}, {4, 6}};

        int[][] actual = solution.mergeArrays(nums1, nums2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [[2,4],[3,6],[5,5]], nums2 = [[1,3],[4,3]]
        // Output: [[1,3],[2,4],[3,6],[4,3],[5,5]]
        int[][] nums1 = new int[][]{{2, 4}, {3, 6}, {5, 5}};
        int[][] nums2 = new int[][]{{1, 3}, {4, 3}};
        int[][] expected = new int[][]{{1, 3}, {2, 4}, {3, 6}, {4, 3}, {5, 5}};

        int[][] actual = solution.mergeArrays(nums1, nums2);

        assertArrayEquals(expected, actual);
    }
}
