package leetcode.math_bits.lc_1154_day_of_the_year.java;

// Problem: Day of the Year
// Approach 2/2: 🌟JAVA ☕ || 1 LINE CODE 🎯
// Source: https://leetcode.com/problems/day-of-the-year/

import java.util.*;

import java.time.LocalDate;

/**
 * [PROBLEM STATEMENT]
 * #1154 - Day of the Year (Easy)
 *
 * Given a string date representing a Gregorian calendar date formatted as YYYY-MM-DD, return the day number
 * of the year.
 *
 * Example 1:
 *
 * Input: date = "2019-01-09"
 * Output: 9
 * Explanation: Given date is the 9th day of the year in 2019.
 *
 * Example 2:
 *
 * Input: date = "2019-02-10"
 * Output: 41
 *
 * Constraints:
 *
 * - date.length == 10
 *
 * - date[4] == date[7] == '-', and all other date[i]'s are digits
 *
 * - date represents a calendar date between Jan 1^st, 1900 and Dec 31^st, 2019.
 */
public class Solution1154_DayOfTheYear_Approach2 {
	public int dayOfYear(String date) {
		return LocalDate.parse(date).getDayOfYear();
	}
}
