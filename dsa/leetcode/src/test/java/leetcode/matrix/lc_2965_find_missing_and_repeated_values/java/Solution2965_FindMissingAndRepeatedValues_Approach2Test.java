package leetcode.matrix.lc_2965_find_missing_and_repeated_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2965_FindMissingAndRepeatedValues_Approach2}.
 * Problem: Find Missing and Repeated Values - https://leetcode.com/problems/find-missing-and-repeated-values/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2965_FindMissingAndRepeatedValues_Approach2Test {

    private final Solution2965_FindMissingAndRepeatedValues_Approach2 solution = new Solution2965_FindMissingAndRepeatedValues_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,3],[2,2]]
        // Output: [2,4]
        int[][] grid = new int[][]{{1, 3}, {2, 2}};
        int[] expected = new int[]{2, 4};

        int[] actual = solution.findMissingAndRepeatedValues(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[9,1,7],[8,9,2],[3,4,6]]
        // Output: [9,5]
        int[][] grid = new int[][]{{9, 1, 7}, {8, 9, 2}, {3, 4, 6}};
        int[] expected = new int[]{9, 5};

        int[] actual = solution.findMissingAndRepeatedValues(grid);

        assertArrayEquals(expected, actual);
    }
}
