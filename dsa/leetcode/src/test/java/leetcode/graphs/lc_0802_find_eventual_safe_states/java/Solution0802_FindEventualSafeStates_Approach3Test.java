package leetcode.graphs.lc_0802_find_eventual_safe_states.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0802_FindEventualSafeStates_Approach3}.
 * Problem: Find Eventual Safe States - https://leetcode.com/problems/find-eventual-safe-states/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0802_FindEventualSafeStates_Approach3Test {

    private final Solution0802_FindEventualSafeStates_Approach3 solution = new Solution0802_FindEventualSafeStates_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  graph = [[1,2],[2,3],[5],[0],[5],[],[]]
        // Output: [2,4,5,6]
        int[][] graph = new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        List<Integer> expected = List.of(2, 4, 5, 6);

        List<Integer> actual = solution.eventualSafeNodes(graph);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  graph = [[1,2,3,4],[1,2],[3,4],[0,4],[]]
        // Output: [4]
        int[][] graph = new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}};
        List<Integer> expected = List.of(4);

        List<Integer> actual = solution.eventualSafeNodes(graph);

        assertEquals(expected, actual);
    }
}
