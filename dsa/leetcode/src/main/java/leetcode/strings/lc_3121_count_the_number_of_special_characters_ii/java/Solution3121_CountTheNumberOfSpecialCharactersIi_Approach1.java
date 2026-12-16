package leetcode.strings.lc_3121_count_the_number_of_special_characters_ii.java;

// Problem: Count the Number of Special Characters II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-the-number-of-special-characters-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3121 - Count the Number of Special Characters II (Medium)
 *
 * You are given a string word. A letter c is called special if it appears both in lowercase and uppercase
 * in word, and every lowercase occurrence of c appears before the first uppercase occurrence of c.
 *
 * Return the number of special letters in word.
 *
 * Example 1:
 *
 * Input: word = "aaAbcBC"
 *
 * Output: 3
 *
 * Explanation:
 *
 * The special characters are 'a', 'b', and 'c'.
 *
 * Example 2:
 *
 * Input: word = "abc"
 *
 * Output: 0
 *
 * Explanation:
 *
 * There are no special characters in word.
 *
 * Example 3:
 *
 * Input: word = "AbBCab"
 *
 * Output: 0
 *
 * Explanation:
 *
 * There are no special characters in word.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 2 * 10^5
 *
 * - word consists of only lowercase and uppercase English letters.
 */
public class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1 {

    public int numberOfSpecialChars(String word) {
        int[] lastLow = new int[26];
        int[] firstUp = new int[26];
        Arrays.fill(lastLow, -1);
        Arrays.fill(firstUp, -1);
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isLowerCase(c)) {
                lastLow[c - 'a'] = i;
            } else {
                if (firstUp[c - 'A'] == -1) {
                    firstUp[c - 'A'] = i;
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            if (
                lastLow[i] != -1 && firstUp[i] != -1 && lastLow[i] < firstUp[i]
            ) {
                ans++;
            }
        }
        return ans;
    }
}
