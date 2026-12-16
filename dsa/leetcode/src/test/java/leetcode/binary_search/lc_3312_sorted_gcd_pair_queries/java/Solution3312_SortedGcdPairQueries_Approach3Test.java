package leetcode.binary_search.lc_3312_sorted_gcd_pair_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3312_SortedGcdPairQueries_Approach3}.
 * Problem: Sorted GCD Pair Queries - https://leetcode.com/problems/sorted-gcd-pair-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3312_SortedGcdPairQueries_Approach3Test {

    private final Solution3312_SortedGcdPairQueries_Approach3 solution = new Solution3312_SortedGcdPairQueries_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,4], queries = [0,2,2]
        // Output: [1,2,2]
        int[] nums = new int[]{2, 3, 4};
        long[] queries = new long[]{0L, 2L, 2L};
        int[] expected = new int[]{1, 2, 2};

        int[] actual = solution.gcdValues(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,2,1], queries = [5,3,1,0]
        // Output: [4,2,1,1]
        int[] nums = new int[]{4, 4, 2, 1};
        long[] queries = new long[]{5L, 3L, 1L, 0L};
        int[] expected = new int[]{4, 2, 1, 1};

        int[] actual = solution.gcdValues(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2], queries = [0,0]
        // Output: [2,2]
        int[] nums = new int[]{2, 2};
        long[] queries = new long[]{0L, 0L};
        int[] expected = new int[]{2, 2};

        int[] actual = solution.gcdValues(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
