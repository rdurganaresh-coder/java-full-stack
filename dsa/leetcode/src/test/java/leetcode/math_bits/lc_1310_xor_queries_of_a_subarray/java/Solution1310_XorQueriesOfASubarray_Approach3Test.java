package leetcode.math_bits.lc_1310_xor_queries_of_a_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1310_XorQueriesOfASubarray_Approach3}.
 * Problem: XOR Queries of a Subarray - https://leetcode.com/problems/xor-queries-of-a-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1310_XorQueriesOfASubarray_Approach3Test {

    private final Solution1310_XorQueriesOfASubarray_Approach3 solution = new Solution1310_XorQueriesOfASubarray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
        // Output: [2,7,14,8]
        int[] arr = new int[]{1, 3, 4, 8};
        int[][] queries = new int[][]{{0, 1}, {1, 2}, {0, 3}, {3, 3}};
        int[] expected = new int[]{2, 7, 14, 8};

        int[] actual = solution.xorQueries(arr, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,8,2,10], queries = [[2,3],[1,3],[0,0],[0,3]]
        // Output: [8,0,4,4]
        int[] arr = new int[]{4, 8, 2, 10};
        int[][] queries = new int[][]{{2, 3}, {1, 3}, {0, 0}, {0, 3}};
        int[] expected = new int[]{8, 0, 4, 4};

        int[] actual = solution.xorQueries(arr, queries);

        assertArrayEquals(expected, actual);
    }
}
