package leetcode.trees.lc_2049_count_nodes_with_the_highest_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2049_CountNodesWithTheHighestScore_Approach1}.
 * Problem: Count Nodes With the Highest Score - https://leetcode.com/problems/count-nodes-with-the-highest-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2049_CountNodesWithTheHighestScore_Approach1Test {

    private final Solution2049_CountNodesWithTheHighestScore_Approach1 solution = new Solution2049_CountNodesWithTheHighestScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parents = [-1,2,0,2,0]
        // Output: 3
        int[] parents = new int[]{-1, 2, 0, 2, 0};
        int expected = 3;

        int actual = solution.countHighestScoreNodes(parents);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parents = [-1,2,0]
        // Output: 2
        int[] parents = new int[]{-1, 2, 0};
        int expected = 2;

        int actual = solution.countHighestScoreNodes(parents);

        assertEquals(expected, actual);
    }
}
