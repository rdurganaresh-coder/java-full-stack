package leetcode.matrix.lc_1260_shift_2d_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1260_Shift2dGrid_Approach2}.
 * Problem: Shift 2D Grid - https://leetcode.com/problems/shift-2d-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1260_Shift2dGrid_Approach2Test {

    private final Solution1260_Shift2dGrid_Approach2 solution = new Solution1260_Shift2dGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]], k = 1
        // Output: [[9,1,2],[3,4,5],[6,7,8]]
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 1;
        List<List<Integer>> expected = List.of(List.of(9, 1, 2), List.of(3, 4, 5), List.of(6, 7, 8));

        List<List<Integer>> actual = solution.shiftGrid(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,8,1,9],[19,7,2,5],[4,6,11,10],[12,0,21,13]], k = 4
        // Output: [[12,0,21,13],[3,8,1,9],[19,7,2,5],[4,6,11,10]]
        int[][] grid = new int[][]{{3, 8, 1, 9}, {19, 7, 2, 5}, {4, 6, 11, 10}, {12, 0, 21, 13}};
        int k = 4;
        List<List<Integer>> expected = List.of(List.of(12, 0, 21, 13), List.of(3, 8, 1, 9), List.of(19, 7, 2, 5), List.of(4, 6, 11, 10));

        List<List<Integer>> actual = solution.shiftGrid(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]], k = 9
        // Output: [[1,2,3],[4,5,6],[7,8,9]]
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 9;
        List<List<Integer>> expected = List.of(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9));

        List<List<Integer>> actual = solution.shiftGrid(grid, k);

        assertEquals(expected, actual);
    }
}
