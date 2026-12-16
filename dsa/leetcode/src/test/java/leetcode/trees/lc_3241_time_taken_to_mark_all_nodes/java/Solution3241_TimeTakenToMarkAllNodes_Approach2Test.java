package leetcode.trees.lc_3241_time_taken_to_mark_all_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3241_TimeTakenToMarkAllNodes_Approach2}.
 * Problem: Time Taken to Mark All Nodes - https://leetcode.com/problems/time-taken-to-mark-all-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3241_TimeTakenToMarkAllNodes_Approach2Test {

    private final Solution3241_TimeTakenToMarkAllNodes_Approach2 solution = new Solution3241_TimeTakenToMarkAllNodes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[0,2]]
        // Output: [2,4,3]
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] expected = new int[]{2, 4, 3};

        int[] actual = solution.timeTaken(edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1]]
        // Output: [1,2]
        int[][] edges = new int[][]{{0, 1}};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.timeTaken(edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  edges = [[2,4],[0,1],[2,3],[0,2]]
        // Output: [4,6,3,5,5]
        int[][] edges = new int[][]{{2, 4}, {0, 1}, {2, 3}, {0, 2}};
        int[] expected = new int[]{4, 6, 3, 5, 5};

        int[] actual = solution.timeTaken(edges);

        assertArrayEquals(expected, actual);
    }
}
