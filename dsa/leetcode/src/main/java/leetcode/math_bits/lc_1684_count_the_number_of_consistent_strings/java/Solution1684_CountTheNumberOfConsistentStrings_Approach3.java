package leetcode.math_bits.lc_1684_count_the_number_of_consistent_strings.java;

// Problem: Count the Number of Consistent Strings
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/count-the-number-of-consistent-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1684 - Count the Number of Consistent Strings (Easy)
 *
 * You are given a string allowed consisting of distinct characters and an array of strings words. A string
 * is consistent if all characters in the string appear in the string allowed.
 *
 * Return the number of consistent strings in the array words.
 *
 * Example 1:
 *
 * Input: allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
 * Output: 2
 * Explanation: Strings "aaab" and "baa" are consistent since they only contain characters 'a' and 'b'.
 *
 * Example 2:
 *
 * Input: allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
 * Output: 7
 * Explanation: All strings are consistent.
 *
 * Example 3:
 *
 * Input: allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
 * Output: 4
 * Explanation: Strings "cc", "acd", "ac", and "d" are consistent.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 10^4
 *
 * - 1 <= allowed.length <=^ 26
 *
 * - 1 <= words[i].length <= 10
 *
 * - The characters in allowed are distinct.
 *
 * - words[i] and allowed contain only lowercase English letters.
 */
public class Solution1684_CountTheNumberOfConsistentStrings_Approach3 {

    public int countConsistentStrings(String allowed, String[] words) {
        // Create a set to store the allowed characters
        Set<Character> allowedChars = new HashSet<>();

        // Populate the set with characters from the 'allowed' string
        for (int i = 0; i < allowed.length(); i++) {
            allowedChars.add(allowed.charAt(i));
        }

        int consistentCount = 0;

        // Iterate through each word in the 'words' array
        for (String word : words) {
            boolean isConsistent = true;

            // Check each character of the current word
            for (int i = 0; i < word.length(); i++) {
                char currentChar = word.charAt(i);

                // If the character is not in the allowedChars set, mark as inconsistent and break
                if (!allowedChars.contains(currentChar)) {
                    isConsistent = false;
                    break;
                }
            }

            // If the word is consistent, increment the count
            if (isConsistent) {
                consistentCount++;
            }
        }

        // Return the total count of consistent strings
        return consistentCount;
    }
}
