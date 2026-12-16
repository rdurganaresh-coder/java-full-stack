package leetcode.stacks_queues.lc_3174_clear_digits.java;

// Problem: Clear Digits
// Approach 3/3: Official Editorial #3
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
public class Solution3174_ClearDigits_Approach3 {

    public String clearDigits(String s) {
        // This variable keeps track of the actual length of the resulting string
        int answerLength = 0;
        char[] charArray = s.toCharArray();

        // Iterate through each character in the input string
        for (int charIndex = 0; charIndex < s.length(); charIndex++) {
            // If the current character is a digit
            if (Character.isDigit(s.charAt(charIndex))) {
                // Decrement answerLength to remove the last character from the result
                answerLength--;
            } else {
                // Place the character in the "answer" portion of the string
                charArray[answerLength++] = s.charAt(charIndex);
            }
        }

        // Resize the string to match the actual length of the answer
        s = new String(charArray, 0, answerLength);

        return s;
    }
}
