package leetcode.matrix.lc_2536_increment_submatrices_by_one.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2536_IncrementSubmatricesByOne_Approach2}.
 * Problem: Increment Submatrices by One - https://leetcode.com/problems/increment-submatrices-by-one/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2536_IncrementSubmatricesByOne_Approach2Test {

    private final Solution2536_IncrementSubmatricesByOne_Approach2 solution = new Solution2536_IncrementSubmatricesByOne_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, queries = [[1,1,2,2],[0,0,1,1]]
        // Output: [[1,1,0],[1,2,1],[0,1,1]]
        int n = 3;
        int[][] queries = new int[][]{{1, 1, 2, 2}, {0, 0, 1, 1}};
        int[][] expected = new int[][]{{1, 1, 0}, {1, 2, 1}, {0, 1, 1}};

        int[][] actual = solution.rangeAddQueries(n, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, queries = [[0,0,1,1]]
        // Output: [[1,1],[1,1]]
        int n = 2;
        int[][] queries = new int[][]{{0, 0, 1, 1}};
        int[][] expected = new int[][]{{1, 1}, {1, 1}};

        int[][] actual = solution.rangeAddQueries(n, queries);

        assertArrayEquals(expected, actual);
    }
}
