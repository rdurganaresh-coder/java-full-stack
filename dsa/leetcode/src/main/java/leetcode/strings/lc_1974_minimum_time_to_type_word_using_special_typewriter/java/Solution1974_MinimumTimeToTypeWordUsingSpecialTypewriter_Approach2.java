package leetcode.strings.lc_1974_minimum_time_to_type_word_using_special_typewriter.java;

// Problem: Minimum Time to Type Word Using Special Typewriter
// Approach 2/2: O(n) A beautiful solution with linear time and Math
// Source: https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1974 - Minimum Time to Type Word Using Special Typewriter (Easy)
 *
 * There is a special typewriter with lowercase English letters 'a' to 'z' arranged in a circle with a
 * pointer. A character can only be typed if the pointer is pointing to that character. The pointer is
 * initially pointing to the character 'a'.
 *
 * Each second, you may perform one of the following operations:
 *
 * - Move the pointer one character counterclockwise or clockwise.
 *
 * - Type the character the pointer is currently on.
 *
 * Given a string word, return the minimum number of seconds to type out the characters in word.
 *
 * Example 1:
 *
 * Input: word = "abc"
 * Output: 5
 * Explanation:
 * The characters are printed as follows:
 * - Type the character 'a' in 1 second since the pointer is initially on 'a'.
 * - Move the pointer clockwise to 'b' in 1 second.
 * - Type the character 'b' in 1 second.
 * - Move the pointer clockwise to 'c' in 1 second.
 * - Type the character 'c' in 1 second.
 *
 * Example 2:
 *
 * Input: word = "bza"
 * Output: 7
 * Explanation:
 * The characters are printed as follows:
 * - Move the pointer clockwise to 'b' in 1 second.
 * - Type the character 'b' in 1 second.
 * - Move the pointer counterclockwise to 'z' in 2 seconds.
 * - Type the character 'z' in 1 second.
 * - Move the pointer clockwise to 'a' in 1 second.
 * - Type the character 'a' in 1 second.
 *
 * Example 3:
 *
 * Input: word = "zjpc"
 * Output: 34
 * Explanation:
 * The characters are printed as follows:
 * - Move the pointer counterclockwise to 'z' in 1 second.
 * - Type the character 'z' in 1 second.
 * - Move the pointer clockwise to 'j' in 10 seconds.
 * - Type the character 'j' in 1 second.
 * - Move the pointer clockwise to 'p' in 6 seconds.
 * - Type the character 'p' in 1 second.
 * - Move the pointer counterclockwise to 'c' in 13 seconds.
 * - Type the character 'c' in 1 second.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 100
 *
 * - word consists of lowercase English letters.
 */
public class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2 {
    public int minTimeToType(String word) {
        char[] arr = word.toCharArray();
        int res = Math.min(
                Math.abs('a' - arr[0]),
                Math.abs(Math.abs(arr[0] - 'a') - 26)
        );

        for (int i = 0, j = 1; i < arr.length; i++, j++) {
            if (j == arr.length) continue;
            char char1 = arr[i];
            char char2 = arr[j];

            res += Math.min(
                    Math.abs(char1 - char2),
                    Math.abs(Math.abs(char2 - char1) - 26)
            );
        }

        return res + arr.length;
    }
}
