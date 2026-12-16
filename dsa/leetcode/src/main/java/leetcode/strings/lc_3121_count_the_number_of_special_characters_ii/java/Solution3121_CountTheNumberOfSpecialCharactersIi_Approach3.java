package leetcode.strings.lc_3121_count_the_number_of_special_characters_ii.java;

// Problem: Count the Number of Special Characters II
// Approach 3/3: 🔥AOT BEATS 100% VIDEO | SEE IT IN ACTION🔥
// Source: https://leetcode.com/problems/count-the-number-of-special-characters-ii/

import java.util.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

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
public class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3 {
    public int numberOfSpecialChars(String word) {
        int[] lastLower = new int[26];
        int[] firstUpper = new int[26];

        Arrays.fill(lastLower, -1);
        Arrays.fill(firstUpper, -1);

        Set<Integer> invalid = new HashSet<>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                int idx = ch - 'a';

                lastLower[idx] = i;

                if (firstUpper[idx] != -1) {
                    invalid.add(idx);
                }

            } else {
                int idx = ch - 'A';

                if (firstUpper[idx] == -1) {
                    firstUpper[idx] = i;
                }
            }
        }

        int specialCount = 0;

        for (int i = 0; i < 26; i++) {
            if (lastLower[i] != -1 &&
                firstUpper[i] != -1 &&
                !invalid.contains(i)) {

                specialCount++;
            }
        }

        return specialCount;
    }
}
