package leetcode.math_bits.lc_1154_day_of_the_year.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1154_DayOfTheYear_Approach1}.
 * Problem: Day of the Year - https://leetcode.com/problems/day-of-the-year/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1154_DayOfTheYear_Approach1Test {

    private final Solution1154_DayOfTheYear_Approach1 solution = new Solution1154_DayOfTheYear_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  date = "2019-01-09"
        // Output: 9
        String date = "2019-01-09";
        int expected = 9;

        int actual = solution.dayOfYear(date);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  date = "2019-02-10"
        // Output: 41
        String date = "2019-02-10";
        int expected = 41;

        int actual = solution.dayOfYear(date);

        assertEquals(expected, actual);
    }
}
