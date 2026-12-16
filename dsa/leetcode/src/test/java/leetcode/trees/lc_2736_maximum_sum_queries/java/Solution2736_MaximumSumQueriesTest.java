package leetcode.trees.lc_2736_maximum_sum_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2736_MaximumSumQueries}.
 * Problem: Maximum Sum Queries - https://leetcode.com/problems/maximum-sum-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2736_MaximumSumQueriesTest {

    private final Solution2736_MaximumSumQueries solution = new Solution2736_MaximumSumQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,3,1,2], nums2 = [2,4,9,5], queries = [[4,1],[1,3],[2,5]]
        // Output: [6,10,7]
        int[] nums1 = new int[]{4, 3, 1, 2};
        int[] nums2 = new int[]{2, 4, 9, 5};
        int[][] queries = new int[][]{{4, 1}, {1, 3}, {2, 5}};
        int[] expected = new int[]{6, 10, 7};

        int[] actual = solution.maximumSumQueries(nums1, nums2, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,2,5], nums2 = [2,3,4], queries = [[4,4],[3,2],[1,1]]
        // Output: [9,9,9]
        int[] nums1 = new int[]{3, 2, 5};
        int[] nums2 = new int[]{2, 3, 4};
        int[][] queries = new int[][]{{4, 4}, {3, 2}, {1, 1}};
        int[] expected = new int[]{9, 9, 9};

        int[] actual = solution.maximumSumQueries(nums1, nums2, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [2,1], nums2 = [2,3], queries = [[3,3]]
        // Output: [-1]
        int[] nums1 = new int[]{2, 1};
        int[] nums2 = new int[]{2, 3};
        int[][] queries = new int[][]{{3, 3}};
        int[] expected = new int[]{-1};

        int[] actual = solution.maximumSumQueries(nums1, nums2, queries);

        assertArrayEquals(expected, actual);
    }
}
