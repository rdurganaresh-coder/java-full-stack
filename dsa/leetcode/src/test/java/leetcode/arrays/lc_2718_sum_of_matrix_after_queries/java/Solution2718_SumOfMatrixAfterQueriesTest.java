package leetcode.arrays.lc_2718_sum_of_matrix_after_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2718_SumOfMatrixAfterQueries}.
 * Problem: Sum of Matrix After Queries - https://leetcode.com/problems/sum-of-matrix-after-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2718_SumOfMatrixAfterQueriesTest {

    private final Solution2718_SumOfMatrixAfterQueries solution = new Solution2718_SumOfMatrixAfterQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, queries = [[0,0,1],[1,2,2],[0,2,3],[1,0,4]]
        // Output: 23
        int n = 3;
        int[][] queries = new int[][]{{0, 0, 1}, {1, 2, 2}, {0, 2, 3}, {1, 0, 4}};
        long expected = 23L;

        long actual = solution.matrixSumQueries(n, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, queries = [[0,0,4],[0,1,2],[1,0,1],[0,2,3],[1,2,1]]
        // Output: 17
        int n = 3;
        int[][] queries = new int[][]{{0, 0, 4}, {0, 1, 2}, {1, 0, 1}, {0, 2, 3}, {1, 2, 1}};
        long expected = 17L;

        long actual = solution.matrixSumQueries(n, queries);

        assertEquals(expected, actual);
    }
}
