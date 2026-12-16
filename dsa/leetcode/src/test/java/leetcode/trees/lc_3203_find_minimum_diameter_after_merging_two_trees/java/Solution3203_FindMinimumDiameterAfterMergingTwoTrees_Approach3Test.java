package leetcode.trees.lc_3203_find_minimum_diameter_after_merging_two_trees.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach3}.
 * Problem: Find Minimum Diameter After Merging Two Trees - https://leetcode.com/problems/find-minimum-diameter-after-merging-two-trees/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach3Test {

    private final Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach3 solution = new Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges1 = [[0,1],[0,2],[0,3]], edges2 = [[0,1]]
        // Output: 3
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {0, 3}};
        int[][] edges2 = new int[][]{{0, 1}};
        int expected = 3;

        int actual = solution.minimumDiameterAfterMerge(edges1, edges2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges1 = [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]], edges2 = [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]]
        // Output: 5
        int[][] edges1 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {2, 4}, {2, 5}, {3, 6}, {2, 7}};
        int[][] edges2 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {2, 4}, {2, 5}, {3, 6}, {2, 7}};
        int expected = 5;

        int actual = solution.minimumDiameterAfterMerge(edges1, edges2);

        assertEquals(expected, actual);
    }
}
