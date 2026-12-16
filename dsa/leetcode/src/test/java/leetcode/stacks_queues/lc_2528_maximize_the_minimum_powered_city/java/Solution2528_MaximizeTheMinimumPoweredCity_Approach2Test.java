package leetcode.stacks_queues.lc_2528_maximize_the_minimum_powered_city.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2528_MaximizeTheMinimumPoweredCity_Approach2}.
 * Problem: Maximize the Minimum Powered City - https://leetcode.com/problems/maximize-the-minimum-powered-city/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2528_MaximizeTheMinimumPoweredCity_Approach2Test {

    private final Solution2528_MaximizeTheMinimumPoweredCity_Approach2 solution = new Solution2528_MaximizeTheMinimumPoweredCity_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stations = [1,2,4,5,0], r = 1, k = 2
        // Output: 5
        int[] stations = new int[]{1, 2, 4, 5, 0};
        int r = 1;
        long k = 2L;
        long expected = 5L;

        long actual = solution.maxPower(stations, r, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stations = [4,4,4,4], r = 0, k = 3
        // Output: 4
        int[] stations = new int[]{4, 4, 4, 4};
        int r = 0;
        long k = 3L;
        long expected = 4L;

        long actual = solution.maxPower(stations, r, k);

        assertEquals(expected, actual);
    }
}
