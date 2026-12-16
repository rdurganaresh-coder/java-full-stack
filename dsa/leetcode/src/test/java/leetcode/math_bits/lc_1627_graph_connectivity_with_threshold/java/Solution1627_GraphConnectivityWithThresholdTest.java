package leetcode.math_bits.lc_1627_graph_connectivity_with_threshold.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1627_GraphConnectivityWithThreshold}.
 * Problem: Graph Connectivity With Threshold - https://leetcode.com/problems/graph-connectivity-with-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1627_GraphConnectivityWithThresholdTest {

    private final Solution1627_GraphConnectivityWithThreshold solution = new Solution1627_GraphConnectivityWithThreshold();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, threshold = 2, queries = [[1,4],[2,5],[3,6]]
        // Output: [false,false,true]
        int n = 6;
        int threshold = 2;
        int[][] queries = new int[][]{{1, 4}, {2, 5}, {3, 6}};
        List<Boolean> expected = List.of(false, false, true);

        List<Boolean> actual = solution.areConnected(n, threshold, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, threshold = 0, queries = [[4,5],[3,4],[3,2],[2,6],[1,3]]
        // Output: [true,true,true,true,true]
        int n = 6;
        int threshold = 0;
        int[][] queries = new int[][]{{4, 5}, {3, 4}, {3, 2}, {2, 6}, {1, 3}};
        List<Boolean> expected = List.of(true, true, true, true, true);

        List<Boolean> actual = solution.areConnected(n, threshold, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, threshold = 1, queries = [[4,5],[4,5],[3,2],[2,3],[3,4]]
        // Output: [false,false,false,false,false]
        int n = 5;
        int threshold = 1;
        int[][] queries = new int[][]{{4, 5}, {4, 5}, {3, 2}, {2, 3}, {3, 4}};
        List<Boolean> expected = List.of(false, false, false, false, false);

        List<Boolean> actual = solution.areConnected(n, threshold, queries);

        assertEquals(expected, actual);
    }
}
