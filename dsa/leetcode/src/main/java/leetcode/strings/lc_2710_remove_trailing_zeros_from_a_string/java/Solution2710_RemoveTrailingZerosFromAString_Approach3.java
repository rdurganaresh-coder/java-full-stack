package leetcode.strings.lc_2710_remove_trailing_zeros_from_a_string.java;

// Problem: Remove Trailing Zeros From a String
// Approach 3/3: Solution in Java and C
// Source: https://leetcode.com/problems/remove-trailing-zeros-from-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2710 - Remove Trailing Zeros From a String (Easy)
 *
 * Given a positive integer num represented as a string, return the integer num without trailing zeros as a
 * string.
 *
 * Example 1:
 *
 * Input: num = "51230100"
 * Output: "512301"
 * Explanation: Integer "51230100" has 2 trailing zeros, we remove them and return integer "512301".
 *
 * Example 2:
 *
 * Input: num = "123"
 * Output: "123"
 * Explanation: Integer "123" has no trailing zeros, we return integer "123".
 *
 * Constraints:
 *
 * - 1 <= num.length <= 1000
 *
 * - num consists of only digits.
 *
 * - num doesn't have any leading zeros.
 */
public class Solution2710_RemoveTrailingZerosFromAString_Approach3 {
    public String removeTrailingZeros(String num) {
        int len = num.length();
        for (int i = len - 1; i >= 0; i--) {
            if (num.charAt(i) != '0') {
                return num.substring(0, i + 1);
            }
        }
        return num;
    }
}
