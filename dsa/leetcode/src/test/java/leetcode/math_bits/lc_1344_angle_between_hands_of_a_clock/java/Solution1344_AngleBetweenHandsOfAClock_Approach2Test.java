package leetcode.math_bits.lc_1344_angle_between_hands_of_a_clock.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1344_AngleBetweenHandsOfAClock_Approach2}.
 * Problem: Angle Between Hands of a Clock - https://leetcode.com/problems/angle-between-hands-of-a-clock/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1344_AngleBetweenHandsOfAClock_Approach2Test {

    private final Solution1344_AngleBetweenHandsOfAClock_Approach2 solution = new Solution1344_AngleBetweenHandsOfAClock_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hour = 12, minutes = 30
        // Output: 165
        int hour = 12;
        int minutes = 30;
        double expected = 165.0;

        double actual = solution.angleClock(hour, minutes);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hour = 3, minutes = 30
        // Output: 75
        int hour = 3;
        int minutes = 30;
        double expected = 75.0;

        double actual = solution.angleClock(hour, minutes);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  hour = 3, minutes = 15
        // Output: 7.5
        int hour = 3;
        int minutes = 15;
        double expected = 7.5;

        double actual = solution.angleClock(hour, minutes);

        assertEquals(expected, actual, 1e-5);
    }
}
