package leetcode.matrix.lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1}.
 * Problem: Count Submatrices with Top-Left Element and Sum Less Than k - https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1Test {

    private final Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1 solution = new Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[7,6,3],[6,6,1]], k = 18
        // Output: 4
        int[][] grid = new int[][]{{7, 6, 3}, {6, 6, 1}};
        int k = 18;
        int expected = 4;

        int actual = solution.countSubmatrices(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[7,2,9],[1,5,0],[2,6,6]], k = 20
        // Output: 6
        int[][] grid = new int[][]{{7, 2, 9}, {1, 5, 0}, {2, 6, 6}};
        int k = 20;
        int expected = 6;

        int actual = solution.countSubmatrices(grid, k);

        assertEquals(expected, actual);
    }
}
