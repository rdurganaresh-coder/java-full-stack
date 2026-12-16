package leetcode.heaps.lc_1878_get_biggest_three_rhombus_sums_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2}.
 * Problem: Get Biggest Three Rhombus Sums in a Grid - https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2Test {

    private final Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2 solution = new Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,4,5,1,3],[3,3,4,2,3],[20,30,200,40,10],[1,5,5,4,1],[4,3,2,2,5]]
        // Output: [228,216,211]
        int[][] grid = new int[][]{{3, 4, 5, 1, 3}, {3, 3, 4, 2, 3}, {20, 30, 200, 40, 10}, {1, 5, 5, 4, 1}, {4, 3, 2, 2, 5}};
        int[] expected = new int[]{228, 216, 211};

        int[] actual = solution.getBiggestThree(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [20,9,8]
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[] expected = new int[]{20, 9, 8};

        int[] actual = solution.getBiggestThree(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[7,7,7]]
        // Output: [7]
        int[][] grid = new int[][]{{7, 7, 7}};
        int[] expected = new int[]{7};

        int[] actual = solution.getBiggestThree(grid);

        assertArrayEquals(expected, actual);
    }
}
