package leetcode.trees.lc_1409_queries_on_a_permutation_with_key.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1409_QueriesOnAPermutationWithKey_Approach1}.
 * Problem: Queries on a Permutation With Key - https://leetcode.com/problems/queries-on-a-permutation-with-key/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1409_QueriesOnAPermutationWithKey_Approach1Test {

    private final Solution1409_QueriesOnAPermutationWithKey_Approach1 solution = new Solution1409_QueriesOnAPermutationWithKey_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [3,1,2,1], m = 5
        // Output: [2,1,2,1]
        int[] queries = new int[]{3, 1, 2, 1};
        int m = 5;
        int[] expected = new int[]{2, 1, 2, 1};

        int[] actual = solution.processQueries(queries, m);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [4,1,2,2], m = 4
        // Output: [3,1,2,0]
        int[] queries = new int[]{4, 1, 2, 2};
        int m = 4;
        int[] expected = new int[]{3, 1, 2, 0};

        int[] actual = solution.processQueries(queries, m);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  queries = [7,5,5,8,3], m = 8
        // Output: [6,5,0,7,5]
        int[] queries = new int[]{7, 5, 5, 8, 3};
        int m = 8;
        int[] expected = new int[]{6, 5, 0, 7, 5};

        int[] actual = solution.processQueries(queries, m);

        assertArrayEquals(expected, actual);
    }
}
