package leetcode.math_bits.lc_1154_day_of_the_year.java;

// Problem: Day of the Year
// Approach 1/2: 1154. Day of the Year
// Source: https://leetcode.com/problems/day-of-the-year/

import java.util.*;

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
public class Solution1154_DayOfTheYear_Approach1 {
    public int dayOfYear(String date) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        if (isLeapYear(year)) {
            days[1] = 29;
        }

        int totalDays = 0;
        for(int i = 0; i < month - 1; i++){
            totalDays += days[i];
        }
        totalDays += day;

        return totalDays;
    }

    boolean isLeapYear(int year){
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
