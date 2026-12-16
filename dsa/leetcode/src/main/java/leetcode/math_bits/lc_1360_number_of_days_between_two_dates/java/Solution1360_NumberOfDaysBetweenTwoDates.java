package leetcode.math_bits.lc_1360_number_of_days_between_two_dates.java;

// Problem: Number of Days Between Two Dates
// Approach 1/1: 7MS || 🌟JAVA ☕ || 3 LINE CODE 🎯
// Source: https://leetcode.com/problems/number-of-days-between-two-dates/

import java.util.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * [PROBLEM STATEMENT]
 * #1360 - Number of Days Between Two Dates (Easy)
 *
 * Write a program to count the number of days between two dates.
 *
 * The two dates are given as strings, their format is YYYY-MM-DD as shown in the examples.
 *
 * Example 1:
 *
 * Input: date1 = "2019-06-29", date2 = "2019-06-30"
 * Output: 1
 *
 * Example 2:
 *
 * Input: date1 = "2020-01-15", date2 = "2019-12-31"
 * Output: 15
 *
 * Constraints:
 *
 * - The given dates are valid dates between the years 1971 and 2100.
 */
public class Solution1360_NumberOfDaysBetweenTwoDates {
    public int daysBetweenDates(String date1, String date2) {
        // parse the input strings into LocalDate objects
        LocalDate d1 = LocalDate.parse(date1);
        LocalDate d2 = LocalDate.parse(date2);

        // calculate the absolute difference in days
        return (int) Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }
}
