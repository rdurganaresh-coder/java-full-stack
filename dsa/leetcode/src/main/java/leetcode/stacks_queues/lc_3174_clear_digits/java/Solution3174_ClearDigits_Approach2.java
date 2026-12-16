package leetcode.stacks_queues.lc_3174_clear_digits.java;

// Problem: Clear Digits
// Approach 2/3: Official Editorial #2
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
public class Solution3174_ClearDigits_Approach2 {

    public String clearDigits(String s) {
        StringBuilder answer = new StringBuilder();

        // Iterate over each character in the input string
        for (int charIndex = 0; charIndex < s.length(); charIndex++) {
            // If the current character is a digit
            if (Character.isDigit(s.charAt(charIndex))) {
                // Remove the last character
                answer.setLength(answer.length() - 1);
            } else {
                // If the character is not a digit, add it to the answer
                answer.append(s.charAt(charIndex));
            }
        }

        return answer.toString();
    }
}
