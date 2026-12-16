package leetcode.arrays.lc_1109_corporate_flight_bookings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1109_CorporateFlightBookings_Approach2}.
 * Problem: Corporate Flight Bookings - https://leetcode.com/problems/corporate-flight-bookings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1109_CorporateFlightBookings_Approach2Test {

    private final Solution1109_CorporateFlightBookings_Approach2 solution = new Solution1109_CorporateFlightBookings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
        // Output: [10,55,45,25,25]
        int[][] bookings = new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}};
        int n = 5;
        int[] expected = new int[]{10, 55, 45, 25, 25};

        int[] actual = solution.corpFlightBookings(bookings, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bookings = [[1,2,10],[2,2,15]], n = 2
        // Output: [10,25]
        int[][] bookings = new int[][]{{1, 2, 10}, {2, 2, 15}};
        int n = 2;
        int[] expected = new int[]{10, 25};

        int[] actual = solution.corpFlightBookings(bookings, n);

        assertArrayEquals(expected, actual);
    }
}
