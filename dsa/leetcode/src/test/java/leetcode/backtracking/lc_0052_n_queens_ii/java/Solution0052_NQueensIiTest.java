package leetcode.backtracking.lc_0052_n_queens_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0052_NQueensIi}.
 * Problem: N-Queens II - https://leetcode.com/problems/n-queens-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0052_NQueensIiTest {

    private final Solution0052_NQueensIi solution = new Solution0052_NQueensIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 2
        int n = 4;
        int expected = 2;

        int actual = solution.totalNQueens(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.totalNQueens(n);

        assertEquals(expected, actual);
    }
}
