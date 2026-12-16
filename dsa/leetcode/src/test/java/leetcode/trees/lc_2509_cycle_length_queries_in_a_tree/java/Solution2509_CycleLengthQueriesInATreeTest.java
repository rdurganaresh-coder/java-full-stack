package leetcode.trees.lc_2509_cycle_length_queries_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2509_CycleLengthQueriesInATree}.
 * Problem: Cycle Length Queries in a Tree - https://leetcode.com/problems/cycle-length-queries-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2509_CycleLengthQueriesInATreeTest {

    private final Solution2509_CycleLengthQueriesInATree solution = new Solution2509_CycleLengthQueriesInATree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, queries = [[5,3],[4,7],[2,3]]
        // Output: [4,5,3]
        int n = 3;
        int[][] queries = new int[][]{{5, 3}, {4, 7}, {2, 3}};
        int[] expected = new int[]{4, 5, 3};

        int[] actual = solution.cycleLengthQueries(n, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, queries = [[1,2]]
        // Output: [2]
        int n = 2;
        int[][] queries = new int[][]{{1, 2}};
        int[] expected = new int[]{2};

        int[] actual = solution.cycleLengthQueries(n, queries);

        assertArrayEquals(expected, actual);
    }
}
