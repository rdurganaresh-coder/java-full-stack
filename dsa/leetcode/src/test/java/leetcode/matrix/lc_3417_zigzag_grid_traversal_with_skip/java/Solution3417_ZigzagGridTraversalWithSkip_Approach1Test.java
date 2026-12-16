package leetcode.matrix.lc_3417_zigzag_grid_traversal_with_skip.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3417_ZigzagGridTraversalWithSkip_Approach1}.
 * Problem: Zigzag Grid Traversal With Skip - https://leetcode.com/problems/zigzag-grid-traversal-with-skip/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3417_ZigzagGridTraversalWithSkip_Approach1Test {

    private final Solution3417_ZigzagGridTraversalWithSkip_Approach1 solution = new Solution3417_ZigzagGridTraversalWithSkip_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2],[3,4]]
        // Output: [1,4]
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        List<Integer> expected = List.of(1, 4);

        List<Integer> actual = solution.zigzagTraversal(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[2,1],[2,1],[2,1]]
        // Output: [2,1,2]
        int[][] grid = new int[][]{{2, 1}, {2, 1}, {2, 1}};
        List<Integer> expected = List.of(2, 1, 2);

        List<Integer> actual = solution.zigzagTraversal(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [1,3,5,7,9]
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> expected = List.of(1, 3, 5, 7, 9);

        List<Integer> actual = solution.zigzagTraversal(grid);

        assertEquals(expected, actual);
    }
}
