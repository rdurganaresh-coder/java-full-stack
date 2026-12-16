package leetcode.math_bits.lc_1360_number_of_days_between_two_dates.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1360_NumberOfDaysBetweenTwoDates}.
 * Problem: Number of Days Between Two Dates - https://leetcode.com/problems/number-of-days-between-two-dates/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1360_NumberOfDaysBetweenTwoDatesTest {

    private final Solution1360_NumberOfDaysBetweenTwoDates solution = new Solution1360_NumberOfDaysBetweenTwoDates();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  date1 = "2019-06-29", date2 = "2019-06-30"
        // Output: 1
        String date1 = "2019-06-29";
        String date2 = "2019-06-30";
        int expected = 1;

        int actual = solution.daysBetweenDates(date1, date2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  date1 = "2020-01-15", date2 = "2019-12-31"
        // Output: 15
        String date1 = "2020-01-15";
        String date2 = "2019-12-31";
        int expected = 15;

        int actual = solution.daysBetweenDates(date1, date2);

        assertEquals(expected, actual);
    }
}
