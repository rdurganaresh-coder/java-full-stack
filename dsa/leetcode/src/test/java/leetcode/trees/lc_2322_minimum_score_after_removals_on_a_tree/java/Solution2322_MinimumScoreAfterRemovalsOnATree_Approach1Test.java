package leetcode.trees.lc_2322_minimum_score_after_removals_on_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1}.
 * Problem: Minimum Score After Removals on a Tree - https://leetcode.com/problems/minimum-score-after-removals-on-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1Test {

    private final Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1 solution = new Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,5,4,11], edges = [[0,1],[1,2],[1,3],[3,4]]
        // Output: 9
        int[] nums = new int[]{1, 5, 5, 4, 11};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}};
        int expected = 9;

        int actual = solution.minimumScore(nums, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,2,4,4,2], edges = [[0,1],[1,2],[5,2],[4,3],[1,3]]
        // Output: 0
        int[] nums = new int[]{5, 5, 2, 4, 4, 2};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {5, 2}, {4, 3}, {1, 3}};
        int expected = 0;

        int actual = solution.minimumScore(nums, edges);

        assertEquals(expected, actual);
    }
}
