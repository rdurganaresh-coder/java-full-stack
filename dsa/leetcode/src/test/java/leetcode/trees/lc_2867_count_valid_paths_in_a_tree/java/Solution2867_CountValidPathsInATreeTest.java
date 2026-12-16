package leetcode.trees.lc_2867_count_valid_paths_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2867_CountValidPathsInATree}.
 * Problem: Count Valid Paths in a Tree - https://leetcode.com/problems/count-valid-paths-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2867_CountValidPathsInATreeTest {

    private final Solution2867_CountValidPathsInATree solution = new Solution2867_CountValidPathsInATree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
        // Output: 4
        int n = 5;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {2, 4}, {2, 5}};
        long expected = 4L;

        long actual = solution.countPaths(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
        // Output: 6
        int n = 6;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {2, 4}, {3, 5}, {3, 6}};
        long expected = 6L;

        long actual = solution.countPaths(n, edges);

        assertEquals(expected, actual);
    }
}
