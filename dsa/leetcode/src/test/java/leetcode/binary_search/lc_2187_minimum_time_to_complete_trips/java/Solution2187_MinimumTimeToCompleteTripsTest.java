package leetcode.binary_search.lc_2187_minimum_time_to_complete_trips.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2187_MinimumTimeToCompleteTrips}.
 * Problem: Minimum Time to Complete Trips - https://leetcode.com/problems/minimum-time-to-complete-trips/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2187_MinimumTimeToCompleteTripsTest {

    private final Solution2187_MinimumTimeToCompleteTrips solution = new Solution2187_MinimumTimeToCompleteTrips();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  time = [1,2,3], totalTrips = 5
        // Output: 3
        int[] time = new int[]{1, 2, 3};
        int totalTrips = 5;
        long expected = 3L;

        long actual = solution.minimumTime(time, totalTrips);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  time = [2], totalTrips = 1
        // Output: 2
        int[] time = new int[]{2};
        int totalTrips = 1;
        long expected = 2L;

        long actual = solution.minimumTime(time, totalTrips);

        assertEquals(expected, actual);
    }
}
