package leetcode.heaps.lc_3080_mark_elements_on_array_by_performing_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3080_MarkElementsOnArrayByPerformingQueries}.
 * Problem: Mark Elements on Array by Performing Queries - https://leetcode.com/problems/mark-elements-on-array-by-performing-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3080_MarkElementsOnArrayByPerformingQueriesTest {

    private final Solution3080_MarkElementsOnArrayByPerformingQueries solution = new Solution3080_MarkElementsOnArrayByPerformingQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,1,2,3,1], queries = [[1,2],[3,3],[4,2]]
        // Output: [8,3,0]
        int[] nums = new int[]{1, 2, 2, 1, 2, 3, 1};
        int[][] queries = new int[][]{{1, 2}, {3, 3}, {4, 2}};
        long[] expected = new long[]{8L, 3L, 0L};

        long[] actual = solution.unmarkedSumArray(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,2,3], queries = [[0,1]]
        // Output: [7]
        int[] nums = new int[]{1, 4, 2, 3};
        int[][] queries = new int[][]{{0, 1}};
        long[] expected = new long[]{7L};

        long[] actual = solution.unmarkedSumArray(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
