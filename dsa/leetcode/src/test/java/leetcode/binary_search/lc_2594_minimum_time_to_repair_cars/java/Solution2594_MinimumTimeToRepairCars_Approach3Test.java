package leetcode.binary_search.lc_2594_minimum_time_to_repair_cars.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2594_MinimumTimeToRepairCars_Approach3}.
 * Problem: Minimum Time to Repair Cars - https://leetcode.com/problems/minimum-time-to-repair-cars/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2594_MinimumTimeToRepairCars_Approach3Test {

    private final Solution2594_MinimumTimeToRepairCars_Approach3 solution = new Solution2594_MinimumTimeToRepairCars_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ranks = [4,2,3,1], cars = 10
        // Output: 16
        int[] ranks = new int[]{4, 2, 3, 1};
        int cars = 10;
        long expected = 16L;

        long actual = solution.repairCars(ranks, cars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ranks = [5,1,8], cars = 6
        // Output: 16
        int[] ranks = new int[]{5, 1, 8};
        int cars = 6;
        long expected = 16L;

        long actual = solution.repairCars(ranks, cars);

        assertEquals(expected, actual);
    }
}
