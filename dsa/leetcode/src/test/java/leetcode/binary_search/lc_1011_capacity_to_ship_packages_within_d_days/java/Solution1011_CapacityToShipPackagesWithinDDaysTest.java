package leetcode.binary_search.lc_1011_capacity_to_ship_packages_within_d_days.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1011_CapacityToShipPackagesWithinDDays}.
 * Problem: Capacity To Ship Packages Within D Days - https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1011_CapacityToShipPackagesWithinDDaysTest {

    private final Solution1011_CapacityToShipPackagesWithinDDays solution = new Solution1011_CapacityToShipPackagesWithinDDays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  weights = [1,2,3,4,5,6,7,8,9,10], days = 5
        // Output: 15
        int[] weights = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;
        int expected = 15;

        int actual = solution.shipWithinDays(weights, days);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  weights = [3,2,2,4,1,4], days = 3
        // Output: 6
        int[] weights = new int[]{3, 2, 2, 4, 1, 4};
        int days = 3;
        int expected = 6;

        int actual = solution.shipWithinDays(weights, days);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  weights = [1,2,3,1,1], days = 4
        // Output: 3
        int[] weights = new int[]{1, 2, 3, 1, 1};
        int days = 4;
        int expected = 3;

        int actual = solution.shipWithinDays(weights, days);

        assertEquals(expected, actual);
    }
}
