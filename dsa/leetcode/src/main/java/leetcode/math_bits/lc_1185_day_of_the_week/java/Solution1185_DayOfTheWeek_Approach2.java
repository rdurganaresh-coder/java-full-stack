package leetcode.math_bits.lc_1185_day_of_the_week.java;

// Problem: Day of the Week
// Approach 2/2: 0MS || ✅ BEATS 100% PROOF || 🌟JAVA ☕
// Source: https://leetcode.com/problems/day-of-the-week/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1185 - Day of the Week (Easy)
 *
 * Given a date, return the corresponding day of the week for that date.
 *
 * The input is given as three integers representing the day, month and year respectively.
 *
 * Return the answer as one of the following values {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday",
 * "Friday", "Saturday"}.
 *
 * Note: January 1, 1971 was a Friday.
 *
 * Example 1:
 *
 * Input: day = 31, month = 8, year = 2019
 * Output: "Saturday"
 *
 * Example 2:
 *
 * Input: day = 18, month = 7, year = 1999
 * Output: "Sunday"
 *
 * Example 3:
 *
 * Input: day = 15, month = 8, year = 1993
 * Output: "Sunday"
 *
 * Constraints:
 *
 * - The given dates are valid dates between the years 1971 and 2100.
 */
public class Solution1185_DayOfTheWeek_Approach2 {
    public String dayOfTheWeek(int day, int month, int year) {

        String[] s = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };

        int[] m = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        int d = day;
        for (int i = 1; i < month; i++)  d += m[i];
        
        if (isLeapYear(year) && month > 2)  d++;

        year--;
        d += (year + (year / 4) - (year / 100) + (year / 400)) % 7;

        return s[(d) % 7];
    }

    private boolean isLeapYear(int year) {
        return (year % 400 == 0) || ((year % 100 != 0) && (year % 4 == 0));
    }

}
