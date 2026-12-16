package leetcode.strings.lc_0058_length_of_last_word.java;

// Problem: Length of Last Word
// Approach 1/2: Beats 100%✅| Easy & Optimized Solution🚀| JAVA/C++/Python/JS | O(n) Time & O(1) Space
// Source: https://leetcode.com/problems/length-of-last-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #58 - Length of Last Word (Easy)
 *
 * Given a string s consisting of words and spaces, return the length of the last word in the string.
 *
 * A word is a maximal substring consisting of non-space characters only.
 *
 * Example 1:
 *
 * Input: s = "Hello World"
 * Output: 5
 * Explanation: The last word is "World" with length 5.
 *
 * Example 2:
 *
 * Input: s = "   fly me   to   the moon  "
 * Output: 4
 * Explanation: The last word is "moon" with length 4.
 *
 * Example 3:
 *
 * Input: s = "luffy is still joyboy"
 * Output: 6
 * Explanation: The last word is "joyboy" with length 6.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of only English letters and spaces ' '.
 *
 * - There will be at least one word in s.
 */
public class Solution0058_LengthOfLastWord_Approach1 {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int i = n - 1;
        int len = 0;

        while(i >= 0 && s.charAt(i) == ' '){
            i--;
        }
        while(i >= 0 && s.charAt(i) != ' '){
            len++;
            i--;
        }
        return len;
    }
}
