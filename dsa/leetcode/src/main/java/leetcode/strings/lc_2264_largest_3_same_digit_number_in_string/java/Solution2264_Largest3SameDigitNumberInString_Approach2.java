package leetcode.strings.lc_2264_largest_3_same_digit_number_in_string.java;

// Problem: Largest 3-Same-Digit Number in String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/largest-3-same-digit-number-in-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2264 - Largest 3-Same-Digit Number in String (Easy)
 *
 * You are given a string num representing a large integer. An integer is good if it meets the following
 * conditions:
 *
 * - It is a substring of num with length 3.
 *
 * - It consists of only one unique digit.
 *
 * Return the maximum good integer as a string or an empty string "" if no such integer exists.
 *
 * Note:
 *
 * - A substring is a contiguous sequence of characters within a string.
 *
 * - There may be leading zeroes in num or a good integer.
 *
 * Example 1:
 *
 * Input: num = "6777133339"
 * Output: "777"
 * Explanation: There are two distinct good integers: "777" and "333".
 * "777" is the largest, so we return "777".
 *
 * Example 2:
 *
 * Input: num = "2300019"
 * Output: "000"
 * Explanation: "000" is the only good integer.
 *
 * Example 3:
 *
 * Input: num = "42352338"
 * Output: ""
 * Explanation: No substring of length 3 consists of only one unique digit. Therefore, there are no good
 * integers.
 *
 * Constraints:
 *
 * - 3 <= num.length <= 1000
 *
 * - num only consists of digits.
 */
public class Solution2264_Largest3SameDigitNumberInString_Approach2 {
    public String largestGoodInteger(String num) {
        // Assign 'maxDigit' to the NUL character (smallest ASCII value character)
        char maxDigit = '\0';

        // Iterate on characters of the num string.
        for (int index = 0; index <= num.length() - 3; ++index) {
            // If 3 consecutive characters are the same, 
            // store the character in 'maxDigit' if it's bigger than what it already stores.
            if (num.charAt(index) == num.charAt(index + 1) && num.charAt(index) == num.charAt(index + 2)) {
                maxDigit = (char) Math.max(maxDigit, num.charAt(index));
            }
        }

        // If 'maxDigit' is NUL, return an empty string; otherwise, return a string of size 3 with 'maxDigit' characters.
        return maxDigit == '\0' ? "" : new String(new char[]{maxDigit, maxDigit, maxDigit});
    }
}
