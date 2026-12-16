package leetcode.arrays.lc_1184_distance_between_bus_stops.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1184_DistanceBetweenBusStops}.
 * Problem: Distance Between Bus Stops - https://leetcode.com/problems/distance-between-bus-stops/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1184_DistanceBetweenBusStopsTest {

    private final Solution1184_DistanceBetweenBusStops solution = new Solution1184_DistanceBetweenBusStops();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  distance = [1,2,3,4], start = 0, destination = 1
        // Output: 1
        int[] distance = new int[]{1, 2, 3, 4};
        int start = 0;
        int destination = 1;
        int expected = 1;

        int actual = solution.distanceBetweenBusStops(distance, start, destination);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  distance = [1,2,3,4], start = 0, destination = 2
        // Output: 3
        int[] distance = new int[]{1, 2, 3, 4};
        int start = 0;
        int destination = 2;
        int expected = 3;

        int actual = solution.distanceBetweenBusStops(distance, start, destination);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  distance = [1,2,3,4], start = 0, destination = 3
        // Output: 4
        int[] distance = new int[]{1, 2, 3, 4};
        int start = 0;
        int destination = 3;
        int expected = 4;

        int actual = solution.distanceBetweenBusStops(distance, start, destination);

        assertEquals(expected, actual);
    }
}
