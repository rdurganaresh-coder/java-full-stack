package leetcode.arrays.lc_2242_maximum_score_of_a_node_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2242_MaximumScoreOfANodeSequence}.
 * Problem: Maximum Score of a Node Sequence - https://leetcode.com/problems/maximum-score-of-a-node-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2242_MaximumScoreOfANodeSequenceTest {

    private final Solution2242_MaximumScoreOfANodeSequence solution = new Solution2242_MaximumScoreOfANodeSequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  scores = [5,2,9,8,4], edges = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
        // Output: 24
        int[] scores = new int[]{5, 2, 9, 8, 4};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {0, 2}, {1, 3}, {2, 4}};
        int expected = 24;

        int actual = solution.maximumScore(scores, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  scores = [9,20,6,4,11,12], edges = [[0,3],[5,3],[2,4],[1,3]]
        // Output: -1
        int[] scores = new int[]{9, 20, 6, 4, 11, 12};
        int[][] edges = new int[][]{{0, 3}, {5, 3}, {2, 4}, {1, 3}};
        int expected = -1;

        int actual = solution.maximumScore(scores, edges);

        assertEquals(expected, actual);
    }
}
