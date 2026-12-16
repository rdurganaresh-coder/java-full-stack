package leetcode.trees.lc_2925_maximum_score_after_applying_operations_on_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2925_MaximumScoreAfterApplyingOperationsOnATree}.
 * Problem: Maximum Score After Applying Operations on a Tree - https://leetcode.com/problems/maximum-score-after-applying-operations-on-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2925_MaximumScoreAfterApplyingOperationsOnATreeTest {

    private final Solution2925_MaximumScoreAfterApplyingOperationsOnATree solution = new Solution2925_MaximumScoreAfterApplyingOperationsOnATree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[0,2],[0,3],[2,4],[4,5]], values = [5,2,5,2,1,1]
        // Output: 11
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {0, 3}, {2, 4}, {4, 5}};
        int[] values = new int[]{5, 2, 5, 2, 1, 1};
        long expected = 11L;

        long actual = solution.maximumScoreAfterOperations(edges, values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], values = [20,10,9,7,4,3,5]
        // Output: 40
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        int[] values = new int[]{20, 10, 9, 7, 4, 3, 5};
        long expected = 40L;

        long actual = solution.maximumScoreAfterOperations(edges, values);

        assertEquals(expected, actual);
    }
}
