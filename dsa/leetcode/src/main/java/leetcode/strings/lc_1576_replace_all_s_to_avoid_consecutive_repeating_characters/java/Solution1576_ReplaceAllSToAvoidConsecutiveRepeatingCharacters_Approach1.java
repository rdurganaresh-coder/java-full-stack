package leetcode.strings.lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters.java;

// Problem: Replace All ?'s to Avoid Consecutive Repeating Characters
// Approach 1/2: 💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌
// Source: https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1576 - Replace All ?'s to Avoid Consecutive Repeating Characters (Easy)
 *
 * Given a string s containing only lowercase English letters and the '?' character, convert all the '?'
 * characters into lowercase letters such that the final string does not contain any consecutive repeating
 * characters. You cannot modify the non '?' characters.
 *
 * It is guaranteed that there are no consecutive repeating characters in the given string except for '?'.
 *
 * Return the final string after all the conversions (possibly zero) have been made. If there is more than
 * one solution, return any of them. It can be shown that an answer is always possible with the given
 * constraints.
 *
 * Example 1:
 *
 * Input: s = "?zs"
 * Output: "azs"
 * Explanation: There are 25 solutions for this problem. From "azs" to "yzs", all are valid. Only "z" is an
 * invalid modification as the string will consist of consecutive repeating characters in "zzs".
 *
 * Example 2:
 *
 * Input: s = "ubv?w"
 * Output: "ubvaw"
 * Explanation: There are 24 solutions for this problem. Only "v" and "w" are invalid modifications as the
 * strings will consist of consecutive repeating characters in "ubvvw" and "ubvww".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consist of lowercase English letters and '?'.
 */
public class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1 {
    public String modifyString(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] == '?') {
                char left = (i > 0) ? arr[i - 1] : ' ';
                char right = (i + 1 < n) ? arr[i + 1] : ' ';

                if (left != 'a' && right != 'a') arr[i] = 'a';
                else if (left != 'b' && right != 'b') arr[i] = 'b';
                else arr[i] = 'c';
            }
        }
        return new String(arr);
    }
}
