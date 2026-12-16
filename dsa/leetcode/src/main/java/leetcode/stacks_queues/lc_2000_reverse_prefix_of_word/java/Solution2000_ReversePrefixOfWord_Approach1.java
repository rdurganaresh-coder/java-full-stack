package leetcode.stacks_queues.lc_2000_reverse_prefix_of_word.java;

// Problem: Reverse Prefix of Word
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/reverse-prefix-of-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2000 - Reverse Prefix of Word (Easy)
 *
 * Given a 0-indexed string word and a character ch, reverse the segment of word that starts at index 0 and
 * ends at the index of the first occurrence of ch (inclusive). If the character ch does not exist in word,
 * do nothing.
 *
 * - For example, if word = "abcdefd" and ch = "d", then you should reverse the segment that starts at 0 and
 * ends at 3 (inclusive). The resulting string will be "dcbaefd".
 *
 * Return the resulting string.
 *
 * Example 1:
 *
 * Input: word = "abcdefd", ch = "d"
 * Output: "dcbaefd"
 * Explanation: The first occurrence of "d" is at index 3.
 * Reverse the part of word from 0 to 3 (inclusive), the resulting string is "dcbaefd".
 *
 * Example 2:
 *
 * Input: word = "xyxzxe", ch = "z"
 * Output: "zxyxxe"
 * Explanation: The first and only occurrence of "z" is at index 3.
 * Reverse the part of word from 0 to 3 (inclusive), the resulting string is "zxyxxe".
 *
 * Example 3:
 *
 * Input: word = "abcd", ch = "z"
 * Output: "abcd"
 * Explanation: "z" does not exist in word.
 * You should not do any reverse operation, the resulting string is "abcd".
 *
 * Constraints:
 *
 * - 1 <= word.length <= 250
 *
 * - word consists of lowercase English letters.
 *
 * - ch is a lowercase English letter.
 */
public class Solution2000_ReversePrefixOfWord_Approach1 {
    public String reversePrefix(String word, char ch) {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        int index = 0;
        while (index < word.length()) {
            stack.push(word.charAt(index));
            // Found ch
            if (word.charAt(index) == ch) {
                // Add characters through ch to the result in reverse order
                while (!stack.isEmpty()) {
                    result.append(stack.pop());
                }
                index++;
                // Add the rest of the characters to result
                while (index < word.length()) {
                    result.append(word.charAt(index));
                    index++;
                }
                return result.toString();
            }
            index++;
        }

        return word;
    }
}
