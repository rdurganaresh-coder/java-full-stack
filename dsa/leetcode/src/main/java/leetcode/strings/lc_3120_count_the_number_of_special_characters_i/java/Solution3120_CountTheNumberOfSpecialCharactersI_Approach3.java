package leetcode.strings.lc_3120_count_the_number_of_special_characters_i.java;

// Problem: Count the Number of Special Characters I
// Approach 3/3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/count-the-number-of-special-characters-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3120 - Count the Number of Special Characters I (Easy)
 *
 * You are given a string word. A letter is called special if it appears both in lowercase and uppercase in word.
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
 * The special characters in word are 'a', 'b', and 'c'.
 *
 * Example 2:
 *
 * Input: word = "abc"
 *
 * Output: 0
 *
 * Explanation:
 *
 * No character in word appears in uppercase.
 *
 * Example 3:
 *
 * Input: word = "abBCab"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only special character in word is 'b'.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 50
 *
 * - word consists of only lowercase and uppercase English letters.
 */
public class Solution3120_CountTheNumberOfSpecialCharactersI_Approach3 {
    public int numberOfSpecialChars(String word) {
        
        HashSet<Character> set = new HashSet<>();

        for(char ch : word.toCharArray()) {
            set.add(ch);
        }

        int count = 0;

        for(char ch = 'a'; ch <= 'z'; ch++) {

            if(set.contains(ch) && set.contains((char)(ch - 'a' + 'A'))) {
                count++;
            }
        }

        return count;
    }
}
