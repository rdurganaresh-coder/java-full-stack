package leetcode.dp.lc_1504_count_submatrices_with_all_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1504_CountSubmatricesWithAllOnes_Approach3}.
 * Problem: Count Submatrices With All Ones - https://leetcode.com/problems/count-submatrices-with-all-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1504_CountSubmatricesWithAllOnes_Approach3Test {

    private final Solution1504_CountSubmatricesWithAllOnes_Approach3 solution = new Solution1504_CountSubmatricesWithAllOnes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,0,1],[1,1,0],[1,1,0]]
        // Output: 13
        int[][] mat = new int[][]{{1, 0, 1}, {1, 1, 0}, {1, 1, 0}};
        int expected = 13;

        int actual = solution.numSubmat(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[0,1,1,0],[0,1,1,1],[1,1,1,0]]
        // Output: 24
        int[][] mat = new int[][]{{0, 1, 1, 0}, {0, 1, 1, 1}, {1, 1, 1, 0}};
        int expected = 24;

        int actual = solution.numSubmat(mat);

        assertEquals(expected, actual);
    }
}
