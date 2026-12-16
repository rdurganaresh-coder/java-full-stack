package leetcode.trees.lc_1519_number_of_nodes_in_the_sub_tree_with_the_same_label.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel}.
 * Problem: Number of Nodes in the Sub-Tree With the Same Label - https://leetcode.com/problems/number-of-nodes-in-the-sub-tree-with-the-same-label/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabelTest {

    private final Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel solution = new Solution1519_NumberOfNodesInTheSubTreeWithTheSameLabel();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], labels = "abaedcd"
        // Output: [2,1,1,1,1,1,1]
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 4}, {1, 5}, {2, 3}, {2, 6}};
        String labels = "abaedcd";
        int[] expected = new int[]{2, 1, 1, 1, 1, 1, 1};

        int[] actual = solution.countSubTrees(n, edges, labels);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[0,1],[1,2],[0,3]], labels = "bbbb"
        // Output: [4,2,1,1]
        int n = 4;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {0, 3}};
        String labels = "bbbb";
        int[] expected = new int[]{4, 2, 1, 1};

        int[] actual = solution.countSubTrees(n, edges, labels);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, edges = [[0,1],[0,2],[1,3],[0,4]], labels = "aabab"
        // Output: [3,2,1,1,1]
        int n = 5;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {0, 4}};
        String labels = "aabab";
        int[] expected = new int[]{3, 2, 1, 1, 1};

        int[] actual = solution.countSubTrees(n, edges, labels);

        assertArrayEquals(expected, actual);
    }
}
