package leetcode.strings.lc_2224_minimum_number_of_operations_to_convert_time.java;

// Problem: Minimum Number of Operations to Convert Time
// Approach 1/1: Easy Java Solution in O(1) Time complexity
// Source: https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2224 - Minimum Number of Operations to Convert Time (Easy)
 *
 * You are given two strings current and correct representing two 24-hour times.
 *
 * 24-hour times are formatted as "HH:MM", where HH is between 00 and 23, and MM is between 00 and 59. The
 * earliest 24-hour time is 00:00, and the latest is 23:59.
 *
 * In one operation you can increase the time current by 1, 5, 15, or 60 minutes. You can perform this
 * operation any number of times.
 *
 * Return the minimum number of operations needed to convert current to correct.
 *
 * Example 1:
 *
 * Input: current = "02:30", correct = "04:35"
 * Output: 3
 * Explanation:
 * We can convert current to correct in 3 operations as follows:
 * - Add 60 minutes to current. current becomes "03:30".
 * - Add 60 minutes to current. current becomes "04:30".
 * - Add 5 minutes to current. current becomes "04:35".
 * It can be proven that it is not possible to convert current to correct in fewer than 3 operations.
 *
 * Example 2:
 *
 * Input: current = "11:00", correct = "11:01"
 * Output: 1
 * Explanation: We only have to add one minute to current, so the minimum number of operations needed is 1.
 *
 * Constraints:
 *
 * - current and correct are in the format "HH:MM"
 *
 * - current <= correct
 */
public class Solution2224_MinimumNumberOfOperationsToConvertTime {
    public int convertTime(String current, String correct) {
        int present = 0;
        int fixed = 0; 
        // Convert current time to minutes
        present += (current.charAt(0) - '0') * 10 * 60;
        present += (current.charAt(1) - '0') * 60;
        present += (current.charAt(3) - '0') * 10;
        present += (current.charAt(4) - '0');

        // Convert correct time to minutes
        fixed += (correct.charAt(0) - '0') * 10 * 60;
        fixed += (correct.charAt(1) - '0') * 60;
        fixed += (correct.charAt(3) - '0') * 10;
        fixed += (correct.charAt(4) - '0');

        // Calculate the difference in minutes
        int rem = fixed - present;

        int res = 0;
        // Use 60 minutes operation first
        res += rem / 60;
        rem = rem % 60;
        // Then use 15 minutes operation
        res += rem / 15;
        rem = rem % 15;
        // Then use 5 minutes operation
        res += rem / 5;
        rem = rem % 5;
        // Finally use 1 minute operation
        res += rem / 1;
        rem = rem % 1;

        return res;
    }
}
