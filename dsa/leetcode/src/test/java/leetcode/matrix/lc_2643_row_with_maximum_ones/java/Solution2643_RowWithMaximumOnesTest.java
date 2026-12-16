package leetcode.matrix.lc_2643_row_with_maximum_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2643_RowWithMaximumOnes}.
 * Problem: Row With Maximum Ones - https://leetcode.com/problems/row-with-maximum-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2643_RowWithMaximumOnesTest {

    private final Solution2643_RowWithMaximumOnes solution = new Solution2643_RowWithMaximumOnes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[0,1],[1,0]]
        // Output: [0,1]
        int[][] mat = new int[][]{{0, 1}, {1, 0}};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.rowAndMaximumOnes(mat);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[0,0,0],[0,1,1]]
        // Output: [1,2]
        int[][] mat = new int[][]{{0, 0, 0}, {0, 1, 1}};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.rowAndMaximumOnes(mat);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[0,0],[1,1],[0,0]]
        // Output: [1,2]
        int[][] mat = new int[][]{{0, 0}, {1, 1}, {0, 0}};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.rowAndMaximumOnes(mat);

        assertArrayEquals(expected, actual);
    }
}
