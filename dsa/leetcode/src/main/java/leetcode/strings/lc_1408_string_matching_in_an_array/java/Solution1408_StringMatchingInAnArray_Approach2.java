package leetcode.strings.lc_1408_string_matching_in_an_array.java;

// Problem: String Matching in an Array
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/string-matching-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1408 - String Matching in an Array (Easy)
 *
 * Given an array of string words, return all strings in words that are a substring of another word. You can
 * return the answer in any order.
 *
 * Example 1:
 *
 * Input: words = ["mass","as","hero","superhero"]
 * Output: ["as","hero"]
 * Explanation: "as" is substring of "mass" and "hero" is substring of "superhero".
 * ["hero","as"] is also a valid answer.
 *
 * Example 2:
 *
 * Input: words = ["leetcode","et","code"]
 * Output: ["et","code"]
 * Explanation: "et", "code" are substring of "leetcode".
 *
 * Example 3:
 *
 * Input: words = ["blue","green","bu"]
 * Output: []
 * Explanation: No string of words is substring of another string.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 30
 *
 * - words[i] contains only lowercase English letters.
 *
 * - All the strings of words are unique.
 */
public class Solution1408_StringMatchingInAnArray_Approach2 {

    public List<String> stringMatching(String[] words) {
        List<String> matchingWords = new ArrayList<>();

        // Iterate through each word in the input array.
        for (
            int currentWordIndex = 0;
            currentWordIndex < words.length;
            currentWordIndex++
        ) {
            int[] lps = computeLPSArray(words[currentWordIndex]);
            // Compare the current word with all other words.
            for (
                int otherWordIndex = 0;
                otherWordIndex < words.length;
                otherWordIndex++
            ) {
                if (currentWordIndex == otherWordIndex) continue; // Skip comparing the word with itself.

                // Check if the current word is a substring of another word.
                if (
                    isSubstringOf(
                        words[currentWordIndex],
                        words[otherWordIndex],
                        lps
                    )
                ) {
                    matchingWords.add(words[currentWordIndex]); // Add it to the result list if true.
                    break; // No need to check further for this word.
                }
            }
        }

        return matchingWords;
    }

    // Function to compute the LPS (Longest Prefix Suffix) array for the substring 'sub'.
    private int[] computeLPSArray(String sub) {
        int[] lps = new int[sub.length()];
        int currentIndex = 1;
        int len = 0;

        while (currentIndex < sub.length()) {
            if (sub.charAt(currentIndex) == sub.charAt(len)) {
                len++;
                lps[currentIndex] = len;
                currentIndex++;
            } else {
                if (len > 0) {
                    len = lps[len - 1]; // Backtrack using LPS array to find a shorter match.
                } else {
                    currentIndex++;
                }
            }
        }
        return lps;
    }

    // Function to check if 'sub' is a substring of 'main' using the KMP algorithm.
    private boolean isSubstringOf(String sub, String main, int[] lps) {
        int mainIndex = 0;
        int subIndex = 0;

        while (mainIndex < main.length()) {
            if (main.charAt(mainIndex) == sub.charAt(subIndex)) {
                mainIndex++;
                subIndex++;
                if (subIndex == sub.length()) return true; // Found a match.
            } else {
                if (subIndex > 0) {
                    subIndex = lps[subIndex - 1]; // Use the LPS to skip unnecessary comparisons.
                } else {
                    mainIndex++;
                }
            }
        }
        return false; // No match found.
    }
}
