package leetcode.heaps.lc_2532_time_to_cross_a_bridge.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2532_TimeToCrossABridge}.
 * Problem: Time to Cross a Bridge - https://leetcode.com/problems/time-to-cross-a-bridge/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2532_TimeToCrossABridgeTest {

    private final Solution2532_TimeToCrossABridge solution = new Solution2532_TimeToCrossABridge();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 3, time = [[1,1,2,1],[1,1,3,1],[1,1,4,1]]
        // Output: 6
        int n = 1;
        int k = 3;
        int[][] t = new int[][]{{1, 1, 2, 1}, {1, 1, 3, 1}, {1, 1, 4, 1}};
        int expected = 6;

        int actual = solution.findCrossingTime(n, k, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2, time = [[1,5,1,8],[10,10,10,10]]
        // Output: 37
        int n = 3;
        int k = 2;
        int[][] t = new int[][]{{1, 5, 1, 8}, {10, 10, 10, 10}};
        int expected = 37;

        int actual = solution.findCrossingTime(n, k, t);

        assertEquals(expected, actual);
    }
}
