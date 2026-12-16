package leetcode.math_bits.lc_1185_day_of_the_week.java;

// Problem: Day of the Week
// Approach 1/2: 0 ms || ✅ BEATS 100% PROOF || JAVA || C++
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
public class Solution1185_DayOfTheWeek_Approach1 {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] daY = {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        int[] daysOfMonth = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if( leapYear(year) ){
            daysOfMonth[2] = 29; // Feb has 29 days if it is a leap year
        }
        int daysOfYear = 4; //31st December 1970 is Thursday, so intialize as 4

        //Add the days of the previous years
        for( int i = 1971 ; i < year ; i++){
            if( leapYear(i)){
                daysOfYear += 366;
            }else{
                daysOfYear += 365;
            }
        }
        //Add the days of the previous months
        for( int i = 1 ; i < month ; i++){
            daysOfYear += daysOfMonth[i];
        }
        daysOfYear += day; //Add the current day
        return daY[daysOfYear % 7]; //Modulo divide by 7 to find odd days
    }
    private boolean leapYear(int year){
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
            return true;
        return false; 
    }
}
