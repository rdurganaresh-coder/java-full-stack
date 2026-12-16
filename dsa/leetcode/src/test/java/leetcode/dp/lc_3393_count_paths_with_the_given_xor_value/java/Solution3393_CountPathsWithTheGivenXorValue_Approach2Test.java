package leetcode.dp.lc_3393_count_paths_with_the_given_xor_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3393_CountPathsWithTheGivenXorValue_Approach2}.
 * Problem: Count Paths With the Given XOR Value - https://leetcode.com/problems/count-paths-with-the-given-xor-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3393_CountPathsWithTheGivenXorValue_Approach2Test {

    private final Solution3393_CountPathsWithTheGivenXorValue_Approach2 solution = new Solution3393_CountPathsWithTheGivenXorValue_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2, 1, 5], [7, 10, 0], [12, 6, 4]], k = 11
        // Output: 3
        int[][] grid = new int[][]{{2, 1, 5}, {7, 10, 0}, {12, 6, 4}};
        int k = 11;
        int expected = 3;

        int actual = solution.countPathsWithXorValue(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1, 3, 3, 3], [0, 3, 3, 2], [3, 0, 1, 1]], k = 2
        // Output: 5
        int[][] grid = new int[][]{{1, 3, 3, 3}, {0, 3, 3, 2}, {3, 0, 1, 1}};
        int k = 2;
        int expected = 5;

        int actual = solution.countPathsWithXorValue(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1, 1, 1, 2], [3, 0, 3, 2], [3, 0, 2, 2]], k = 10
        // Output: 0
        int[][] grid = new int[][]{{1, 1, 1, 2}, {3, 0, 3, 2}, {3, 0, 2, 2}};
        int k = 10;
        int expected = 0;

        int actual = solution.countPathsWithXorValue(grid, k);

        assertEquals(expected, actual);
    }
}
