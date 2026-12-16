package leetcode.math_bits.lc_2739_total_distance_traveled.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2739_TotalDistanceTraveled}.
 * Problem: Total Distance Traveled - https://leetcode.com/problems/total-distance-traveled/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2739_TotalDistanceTraveledTest {

    private final Solution2739_TotalDistanceTraveled solution = new Solution2739_TotalDistanceTraveled();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mainTank = 5, additionalTank = 10
        // Output: 60
        int mainTank = 5;
        int additionalTank = 10;
        int expected = 60;

        int actual = solution.distanceTraveled(mainTank, additionalTank);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mainTank = 1, additionalTank = 2
        // Output: 10
        int mainTank = 1;
        int additionalTank = 2;
        int expected = 10;

        int actual = solution.distanceTraveled(mainTank, additionalTank);

        assertEquals(expected, actual);
    }
}
