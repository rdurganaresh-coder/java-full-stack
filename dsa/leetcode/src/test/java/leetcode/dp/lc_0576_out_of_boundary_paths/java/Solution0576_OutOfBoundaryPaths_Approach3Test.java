package leetcode.dp.lc_0576_out_of_boundary_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0576_OutOfBoundaryPaths_Approach3}.
 * Problem: Out of Boundary Paths - https://leetcode.com/problems/out-of-boundary-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0576_OutOfBoundaryPaths_Approach3Test {

    private final Solution0576_OutOfBoundaryPaths_Approach3 solution = new Solution0576_OutOfBoundaryPaths_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 2, n = 2, maxMove = 2, startRow = 0, startColumn = 0
        // Output: 6
        int m = 2;
        int n = 2;
        int N = 2;
        int x = 0;
        int y = 0;
        int expected = 6;

        int actual = solution.findPaths(m, n, N, x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 1, n = 3, maxMove = 3, startRow = 0, startColumn = 1
        // Output: 12
        int m = 1;
        int n = 3;
        int N = 3;
        int x = 0;
        int y = 1;
        int expected = 12;

        int actual = solution.findPaths(m, n, N, x, y);

        assertEquals(expected, actual);
    }
}
