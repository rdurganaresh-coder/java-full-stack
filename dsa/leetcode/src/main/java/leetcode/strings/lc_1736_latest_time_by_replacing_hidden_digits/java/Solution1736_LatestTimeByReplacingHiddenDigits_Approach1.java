package leetcode.strings.lc_1736_latest_time_by_replacing_hidden_digits.java;

// Problem: Latest Time by Replacing Hidden Digits
// Approach 1/2: Optimal Solution in Python, Java, C# (Beats 100%)
// Source: https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1736 - Latest Time by Replacing Hidden Digits (Easy)
 *
 * You are given a string time in the form of  hh:mm, where some of the digits in the string are hidden
 * (represented by ?).
 *
 * The valid times are those inclusively between 00:00 and 23:59.
 *
 * Return the latest valid time you can get from time by replacing the hidden digits.
 *
 * Example 1:
 *
 * Input: time = "2?:?0"
 * Output: "23:50"
 * Explanation: The latest hour beginning with the digit '2' is 23 and the latest minute ending with the
 * digit '0' is 50.
 *
 * Example 2:
 *
 * Input: time = "0?:3?"
 * Output: "09:39"
 *
 * Example 3:
 *
 * Input: time = "1?:22"
 * Output: "19:22"
 *
 * Constraints:
 *
 * - time is in the format hh:mm.
 *
 * - It is guaranteed that you can produce a valid time from the given string.
 */
public class Solution1736_LatestTimeByReplacingHiddenDigits_Approach1 {
    public String maximumTime(String time) {
        StringBuilder result = new StringBuilder();

        // First digit
        if (time.charAt(0) == '?') {
            if (time.charAt(1) >= '4' && time.charAt(1) <= '9') {
                result.append('1');
            } else {
                result.append('2');
            }
        } else {
            result.append(time.charAt(0));
        }

        // Second digit
        if (time.charAt(1) == '?') {
            if (result.charAt(0) == '2') {
                result.append('3');
            } else {
                result.append('9');
            }
        } else {
            result.append(time.charAt(1));
        }

        result.append(':');

        // Third digit
        if (time.charAt(3) == '?') {
            result.append('5');
        } else {
            result.append(time.charAt(3));
        }

        // Fourth digit
        if (time.charAt(4) == '?') {
            result.append('9');
        } else {
            result.append(time.charAt(4));
        }

        return result.toString();
    }
}
