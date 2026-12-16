package leetcode.arrays.lc_1319_number_of_operations_to_make_network_connected.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1319_NumberOfOperationsToMakeNetworkConnected}.
 * Problem: Number of Operations to Make Network Connected - https://leetcode.com/problems/number-of-operations-to-make-network-connected/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1319_NumberOfOperationsToMakeNetworkConnectedTest {

    private final Solution1319_NumberOfOperationsToMakeNetworkConnected solution = new Solution1319_NumberOfOperationsToMakeNetworkConnected();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, connections = [[0,1],[0,2],[1,2]]
        // Output: 1
        int n = 4;
        int[][] connections = new int[][]{{0, 1}, {0, 2}, {1, 2}};
        int expected = 1;

        int actual = solution.makeConnected(n, connections);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, connections = [[0,1],[0,2],[0,3],[1,2],[1,3]]
        // Output: 2
        int n = 6;
        int[][] connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}};
        int expected = 2;

        int actual = solution.makeConnected(n, connections);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
        // Output: -1
        int n = 6;
        int[][] connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}};
        int expected = -1;

        int actual = solution.makeConnected(n, connections);

        assertEquals(expected, actual);
    }
}
