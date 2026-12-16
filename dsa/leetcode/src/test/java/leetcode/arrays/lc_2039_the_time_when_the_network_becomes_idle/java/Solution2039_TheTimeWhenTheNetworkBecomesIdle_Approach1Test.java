package leetcode.arrays.lc_2039_the_time_when_the_network_becomes_idle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1}.
 * Problem: The Time When the Network Becomes Idle - https://leetcode.com/problems/the-time-when-the-network-becomes-idle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1Test {

    private final Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1 solution = new Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[1,2]], patience = [0,2,1]
        // Output: 8
        int[][] edges = new int[][]{{0, 1}, {1, 2}};
        int[] patience = new int[]{0, 2, 1};
        int expected = 8;

        int actual = solution.networkBecomesIdle(edges, patience);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[0,2],[1,2]], patience = [0,10,10]
        // Output: 3
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 2}};
        int[] patience = new int[]{0, 10, 10};
        int expected = 3;

        int actual = solution.networkBecomesIdle(edges, patience);

        assertEquals(expected, actual);
    }
}
