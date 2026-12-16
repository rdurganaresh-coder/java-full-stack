package leetcode.math_bits.lc_1432_max_difference_you_can_get_from_changing_an_integer.java;

// Problem: Max Difference You Can Get From Changing an Integer
// Approach 1/3: Official Editorial #1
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
public class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1 {

    public int maxDiff(int num) {
        int min_num = num;
        int max_num = num;
        for (int x = 0; x < 10; ++x) {
            for (int y = 0; y < 10; ++y) {
                String res = change(num, x, y);
                // Check if there are leading zeros
                if (res.charAt(0) != '0') {
                    int res_i = Integer.parseInt(res);
                    min_num = Math.min(min_num, res_i);
                    max_num = Math.max(max_num, res_i);
                }
            }
        }

        return max_num - min_num;
    }

    public String change(int num, int x, int y) {
        StringBuffer num_s = new StringBuffer(String.valueOf(num));
        int length = num_s.length();
        for (int i = 0; i < length; i++) {
            char digit = num_s.charAt(i);
            if (digit - '0' == x) {
                num_s.setCharAt(i, (char) ('0' + y));
            }
        }
        return num_s.toString();
    }
}
