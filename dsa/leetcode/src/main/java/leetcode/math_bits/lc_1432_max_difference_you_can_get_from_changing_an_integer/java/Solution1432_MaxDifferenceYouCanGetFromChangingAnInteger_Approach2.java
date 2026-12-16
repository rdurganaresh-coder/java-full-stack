package leetcode.math_bits.lc_1432_max_difference_you_can_get_from_changing_an_integer.java;

// Problem: Max Difference You Can Get From Changing an Integer
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1432 - Max Difference You Can Get From Changing an Integer (Medium)
 *
 * You are given an integer num. You will apply the following steps to num two separate times:
 *
 * - Pick a digit x (0 <= x <= 9).
 *
 * - Pick another digit y (0 <= y <= 9). Note y can be equal to x.
 *
 * - Replace all the occurrences of x in the decimal representation of num by y.
 *
 * Let a and b be the two results from applying the operation to num independently.
 *
 * Return the max difference between a and b.
 *
 * Note that neither a nor b may have any leading zeros, and must not be 0.
 *
 * Example 1:
 *
 * Input: num = 555
 * Output: 888
 * Explanation: The first time pick x = 5 and y = 9 and store the new integer in a.
 * The second time pick x = 5 and y = 1 and store the new integer in b.
 * We have now a = 999 and b = 111 and max difference = 888
 *
 * Example 2:
 *
 * Input: num = 9
 * Output: 8
 * Explanation: The first time pick x = 9 and y = 9 and store the new integer in a.
 * The second time pick x = 9 and y = 1 and store the new integer in b.
 * We have now a = 9 and b = 1 and max difference = 8
 *
 * Constraints:
 *
 * - 1 <= num <= 10^8
 */
public class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2 {

    public int maxDiff(int num) {
        StringBuffer min_num = new StringBuffer(String.valueOf(num));
        StringBuffer max_num = new StringBuffer(String.valueOf(num));

        // Find a high position and replace it with 9.
        int max_length = max_num.length();
        for (int i = 0; i < max_length; ++i) {
            char digit = max_num.charAt(i);
            if (digit != '9') {
                replace(max_num, digit, '9');
                break;
            }
        }

        // Replace the most significant bit with 1
        // Or find a high-order digit that is not equal to the highest digit and replace it with 0.
        int min_length = min_num.length();
        for (int i = 0; i < min_length; ++i) {
            char digit = min_num.charAt(i);
            if (i == 0) {
                if (digit != '1') {
                    replace(min_num, digit, '1');
                    break;
                }
            } else {
                if (digit != '0' && digit != min_num.charAt(0)) {
                    replace(min_num, digit, '0');
                    break;
                }
            }
        }

        return (
            Integer.parseInt(max_num.toString()) -
            Integer.parseInt(min_num.toString())
        );
    }

    public void replace(StringBuffer s, char x, char y) {
        int length = s.length();
        for (int i = 0; i < length; ++i) {
            if (s.charAt(i) == x) {
                s.setCharAt(i, y);
            }
        }
    }
}
