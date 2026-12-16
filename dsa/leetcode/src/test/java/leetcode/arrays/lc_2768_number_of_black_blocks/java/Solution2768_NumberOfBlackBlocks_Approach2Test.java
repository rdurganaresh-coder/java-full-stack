package leetcode.arrays.lc_2768_number_of_black_blocks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2768_NumberOfBlackBlocks_Approach2}.
 * Problem: Number of Black Blocks - https://leetcode.com/problems/number-of-black-blocks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2768_NumberOfBlackBlocks_Approach2Test {

    private final Solution2768_NumberOfBlackBlocks_Approach2 solution = new Solution2768_NumberOfBlackBlocks_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 3, coordinates = [[0,0]]
        // Output: [3,1,0,0,0]
        int m = 3;
        int n = 3;
        int[][] coordinates = new int[][]{{0, 0}};
        long[] expected = new long[]{3L, 1L, 0L, 0L, 0L};

        long[] actual = solution.countBlackBlocks(m, n, coordinates);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 3, n = 3, coordinates = [[0,0],[1,1],[0,2]]
        // Output: [0,2,2,0,0]
        int m = 3;
        int n = 3;
        int[][] coordinates = new int[][]{{0, 0}, {1, 1}, {0, 2}};
        long[] expected = new long[]{0L, 2L, 2L, 0L, 0L};

        long[] actual = solution.countBlackBlocks(m, n, coordinates);

        assertArrayEquals(expected, actual);
    }
}
