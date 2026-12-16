package leetcode.trees.lc_1719_number_of_ways_to_reconstruct_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1719_NumberOfWaysToReconstructATree_Approach2}.
 * Problem: Number Of Ways To Reconstruct A Tree - https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1719_NumberOfWaysToReconstructATree_Approach2Test {

    private final Solution1719_NumberOfWaysToReconstructATree_Approach2 solution = new Solution1719_NumberOfWaysToReconstructATree_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pairs = [[1,2],[2,3]]
        // Output: 1
        int[][] pairs = new int[][]{{1, 2}, {2, 3}};
        int expected = 1;

        int actual = solution.checkWays(pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pairs = [[1,2],[2,3],[1,3]]
        // Output: 2
        int[][] pairs = new int[][]{{1, 2}, {2, 3}, {1, 3}};
        int expected = 2;

        int actual = solution.checkWays(pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  pairs = [[1,2],[2,3],[2,4],[1,5]]
        // Output: 0
        int[][] pairs = new int[][]{{1, 2}, {2, 3}, {2, 4}, {1, 5}};
        int expected = 0;

        int actual = solution.checkWays(pairs);

        assertEquals(expected, actual);
    }
}
