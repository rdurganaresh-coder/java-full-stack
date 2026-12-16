package leetcode.graphs.lc_2360_longest_cycle_in_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2360_LongestCycleInAGraph}.
 * Problem: Longest Cycle in a Graph - https://leetcode.com/problems/longest-cycle-in-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2360_LongestCycleInAGraphTest {

    private final Solution2360_LongestCycleInAGraph solution = new Solution2360_LongestCycleInAGraph();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [3,3,4,2,3]
        // Output: 3
        int[] edges = new int[]{3, 3, 4, 2, 3};
        int expected = 3;

        int actual = solution.longestCycle(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [2,-1,3,1]
        // Output: -1
        int[] edges = new int[]{2, -1, 3, 1};
        int expected = -1;

        int actual = solution.longestCycle(edges);

        assertEquals(expected, actual);
    }
}
