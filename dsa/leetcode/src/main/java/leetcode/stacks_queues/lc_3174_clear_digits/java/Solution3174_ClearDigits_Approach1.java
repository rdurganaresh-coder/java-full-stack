package leetcode.stacks_queues.lc_3174_clear_digits.java;

// Problem: Clear Digits
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/clear-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3174 - Clear Digits (Easy)
 *
 * You are given a string s.
 *
 * Your task is to remove all digits by doing this operation repeatedly:
 *
 * - Delete the first digit and the closest non-digit character to its left.
 *
 * Return the resulting string after removing all digits.
 *
 * Note that the operation cannot be performed on a digit that does not have any non-digit character to its left.
 *
 * Example 1:
 *
 * Input: s = "abc"
 *
 * Output: "abc"
 *
 * Explanation:
 *
 * There is no digit in the string.
 *
 * Example 2:
 *
 * Input: s = "cb34"
 *
 * Output: ""
 *
 * Explanation:
 *
 * First, we apply the operation on s[2], and s becomes "c4".
 *
 * Then we apply the operation on s[1], and s becomes "".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists only of lowercase English letters and digits.
 *
 * - The input is generated such that it is possible to delete all digits.
 */
public class Solution3174_ClearDigits_Approach1 {

    public String clearDigits(String s) {
        int charIndex = 0;

        StringBuilder sb = new StringBuilder(s);

        // Until we reach the end of the string
        while (charIndex < sb.length()) {
            if (Character.isDigit(sb.charAt(charIndex))) {
                // Remove the digit from the string
                sb.deleteCharAt(charIndex);
                // Remove the character to the left of the digit
                sb.deleteCharAt(charIndex - 1);
                // Adjust the index to account for the removed character
                charIndex--;
            } else {
                // Move to the next character if it's not a digit
                charIndex++;
            }
        }
        return sb.toString();
    }
}
