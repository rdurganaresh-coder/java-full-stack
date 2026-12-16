package leetcode.trees.lc_2581_count_number_of_possible_root_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2581_CountNumberOfPossibleRootNodes_Approach3}.
 * Problem: Count Number of Possible Root Nodes - https://leetcode.com/problems/count-number-of-possible-root-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2581_CountNumberOfPossibleRootNodes_Approach3Test {

    private final Solution2581_CountNumberOfPossibleRootNodes_Approach3 solution = new Solution2581_CountNumberOfPossibleRootNodes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[1,2],[1,3],[4,2]], guesses = [[1,3],[0,1],[1,0],[2,4]], k = 3
        // Output: 3
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {4, 2}};
        int[][] guesses = new int[][]{{1, 3}, {0, 1}, {1, 0}, {2, 4}};
        int k = 3;
        int expected = 3;

        int actual = solution.rootCount(edges, guesses, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[1,2],[2,3],[3,4]], guesses = [[1,0],[3,4],[2,1],[3,2]], k = 1
        // Output: 5
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        int[][] guesses = new int[][]{{1, 0}, {3, 4}, {2, 1}, {3, 2}};
        int k = 1;
        int expected = 5;

        int actual = solution.rootCount(edges, guesses, k);

        assertEquals(expected, actual);
    }
}
