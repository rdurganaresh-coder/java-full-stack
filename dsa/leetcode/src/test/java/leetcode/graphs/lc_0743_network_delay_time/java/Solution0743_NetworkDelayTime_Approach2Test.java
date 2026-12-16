package leetcode.graphs.lc_0743_network_delay_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0743_NetworkDelayTime_Approach2}.
 * Problem: Network Delay Time - https://leetcode.com/problems/network-delay-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0743_NetworkDelayTime_Approach2Test {

    private final Solution0743_NetworkDelayTime_Approach2 solution = new Solution0743_NetworkDelayTime_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
        // Output: 2
        int[][] times = new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int n = 4;
        int k = 2;
        int expected = 2;

        int actual = solution.networkDelayTime(times, n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  times = [[1,2,1]], n = 2, k = 1
        // Output: 1
        int[][] times = new int[][]{{1, 2, 1}};
        int n = 2;
        int k = 1;
        int expected = 1;

        int actual = solution.networkDelayTime(times, n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  times = [[1,2,1]], n = 2, k = 2
        // Output: -1
        int[][] times = new int[][]{{1, 2, 1}};
        int n = 2;
        int k = 2;
        int expected = -1;

        int actual = solution.networkDelayTime(times, n, k);

        assertEquals(expected, actual);
    }
}
