package leetcode.dp.lc_0871_minimum_number_of_refueling_stops.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0871_MinimumNumberOfRefuelingStops_Approach1}.
 * Problem: Minimum Number of Refueling Stops - https://leetcode.com/problems/minimum-number-of-refueling-stops/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0871_MinimumNumberOfRefuelingStops_Approach1Test {

    private final Solution0871_MinimumNumberOfRefuelingStops_Approach1 solution = new Solution0871_MinimumNumberOfRefuelingStops_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 1, startFuel = 1, stations = []
        // Output: 0
        int target = 1;
        int startFuel = 1;
        int[][] stations = new int[][]{};
        int expected = 0;

        int actual = solution.minRefuelStops(target, startFuel, stations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 100, startFuel = 1, stations = [[10,100]]
        // Output: -1
        int target = 100;
        int startFuel = 1;
        int[][] stations = new int[][]{{10, 100}};
        int expected = -1;

        int actual = solution.minRefuelStops(target, startFuel, stations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
        // Output: 2
        int target = 100;
        int startFuel = 10;
        int[][] stations = new int[][]{{10, 60}, {20, 30}, {30, 30}, {60, 40}};
        int expected = 2;

        int actual = solution.minRefuelStops(target, startFuel, stations);

        assertEquals(expected, actual);
    }
}
