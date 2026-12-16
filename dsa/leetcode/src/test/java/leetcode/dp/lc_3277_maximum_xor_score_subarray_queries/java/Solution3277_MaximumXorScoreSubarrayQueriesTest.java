package leetcode.dp.lc_3277_maximum_xor_score_subarray_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3277_MaximumXorScoreSubarrayQueries}.
 * Problem: Maximum XOR Score Subarray Queries - https://leetcode.com/problems/maximum-xor-score-subarray-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3277_MaximumXorScoreSubarrayQueriesTest {

    private final Solution3277_MaximumXorScoreSubarrayQueries solution = new Solution3277_MaximumXorScoreSubarrayQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,8,4,32,16,1], queries = [[0,2],[1,4],[0,5]]
        // Output: [12,60,60]
        int[] nums = new int[]{2, 8, 4, 32, 16, 1};
        int[][] query = new int[][]{{0, 2}, {1, 4}, {0, 5}};
        int[] expected = new int[]{12, 60, 60};

        int[] actual = solution.maximumSubarrayXor(nums, query);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,7,3,2,8,5,1], queries = [[0,3],[1,5],[2,4],[2,6],[5,6]]
        // Output: [7,14,11,14,5]
        int[] nums = new int[]{0, 7, 3, 2, 8, 5, 1};
        int[][] query = new int[][]{{0, 3}, {1, 5}, {2, 4}, {2, 6}, {5, 6}};
        int[] expected = new int[]{7, 14, 11, 14, 5};

        int[] actual = solution.maximumSubarrayXor(nums, query);

        assertArrayEquals(expected, actual);
    }
}
