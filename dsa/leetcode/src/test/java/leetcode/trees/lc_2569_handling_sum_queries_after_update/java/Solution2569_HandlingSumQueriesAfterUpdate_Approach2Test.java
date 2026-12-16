package leetcode.trees.lc_2569_handling_sum_queries_after_update.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2569_HandlingSumQueriesAfterUpdate_Approach2}.
 * Problem: Handling Sum Queries After Update - https://leetcode.com/problems/handling-sum-queries-after-update/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2569_HandlingSumQueriesAfterUpdate_Approach2Test {

    private final Solution2569_HandlingSumQueriesAfterUpdate_Approach2 solution = new Solution2569_HandlingSumQueriesAfterUpdate_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
        // Output: [3]
        int[] nums1 = new int[]{1, 0, 1};
        int[] nums2 = new int[]{0, 0, 0};
        int[][] queries = new int[][]{{1, 1, 1}, {2, 1, 0}, {3, 0, 0}};
        long[] expected = new long[]{3L};

        long[] actual = solution.handleQuery(nums1, nums2, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
        // Output: [5]
        int[] nums1 = new int[]{1};
        int[] nums2 = new int[]{5};
        int[][] queries = new int[][]{{2, 0, 0}, {3, 0, 0}};
        long[] expected = new long[]{5L};

        long[] actual = solution.handleQuery(nums1, nums2, queries);

        assertArrayEquals(expected, actual);
    }
}
