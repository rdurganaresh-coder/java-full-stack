package leetcode.graphs.lc_0787_cheapest_flights_within_k_stops.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0787_CheapestFlightsWithinKStops}.
 * Problem: Cheapest Flights Within K Stops - https://leetcode.com/problems/cheapest-flights-within-k-stops/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0787_CheapestFlightsWithinKStopsTest {

    private final Solution0787_CheapestFlightsWithinKStops solution = new Solution0787_CheapestFlightsWithinKStops();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
        // Output: 700
        int n = 4;
        int[][] flights = new int[][]{{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        int src = 0;
        int dst = 3;
        int k = 1;
        int expected = 700;

        int actual = solution.findCheapestPrice(n, flights, src, dst, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
        // Output: 200
        int n = 3;
        int[][] flights = new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        int src = 0;
        int dst = 2;
        int k = 1;
        int expected = 200;

        int actual = solution.findCheapestPrice(n, flights, src, dst, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 0
        // Output: 500
        int n = 3;
        int[][] flights = new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        int src = 0;
        int dst = 2;
        int k = 0;
        int expected = 500;

        int actual = solution.findCheapestPrice(n, flights, src, dst, k);

        assertEquals(expected, actual);
    }
}
