package leetcode.stacks_queues.lc_2000_reverse_prefix_of_word.java;

// Problem: Reverse Prefix of Word
// Approach 3/3: Official Editorial #3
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
public class Solution2000_ReversePrefixOfWord_Approach3 {
    public String reversePrefix(String word, char ch) {
        // Add characters to the result in the original order
        char[] result = word.toCharArray();
        int left = 0;

        for (int right = 0; right < word.length(); right++) {
            // We found ch - reverse characters up to ch by swapping
            if (result[right] == ch) {
                while (left < right) {
                    swap(result, left, right);
                    left++;
                    right--;
                }
                return new String(result);
            }
        }
        return word;
    }

    private void swap(char[] characters, int index1, int index2) {
        char temp = characters[index2];
        characters[index2] = characters[index1];
        characters[index1] = temp;
    }
}
