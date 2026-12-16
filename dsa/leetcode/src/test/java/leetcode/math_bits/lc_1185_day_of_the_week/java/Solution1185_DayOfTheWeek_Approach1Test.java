package leetcode.math_bits.lc_1185_day_of_the_week.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1185_DayOfTheWeek_Approach1}.
 * Problem: Day of the Week - https://leetcode.com/problems/day-of-the-week/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1185_DayOfTheWeek_Approach1Test {

    private final Solution1185_DayOfTheWeek_Approach1 solution = new Solution1185_DayOfTheWeek_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  day = 31, month = 8, year = 2019
        // Output: "Saturday"
        int day = 31;
        int month = 8;
        int year = 2019;
        String expected = "Saturday";

        String actual = solution.dayOfTheWeek(day, month, year);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  day = 18, month = 7, year = 1999
        // Output: "Sunday"
        int day = 18;
        int month = 7;
        int year = 1999;
        String expected = "Sunday";

        String actual = solution.dayOfTheWeek(day, month, year);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  day = 15, month = 8, year = 1993
        // Output: "Sunday"
        int day = 15;
        int month = 8;
        int year = 1993;
        String expected = "Sunday";

        String actual = solution.dayOfTheWeek(day, month, year);

        assertEquals(expected, actual);
    }
}
