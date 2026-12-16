package leetcode.two_pointers.lc_0925_long_pressed_name.java;

// Problem: Long Pressed Name
// Approach 2/2: ✅ 100% BEATS | Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/long-pressed-name/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #925 - Long Pressed Name (Easy)
 *
 * Your friend is typing his name into a keyboard. Sometimes, when typing a character c, the key might get
 * long pressed, and the character will be typed 1 or more times.
 *
 * You examine the typed characters of the keyboard. Return True if it is possible that it was your friends
 * name, with some characters (possibly none) being long pressed.
 *
 * Example 1:
 *
 * Input: name = "alex", typed = "aaleex"
 * Output: true
 * Explanation: 'a' and 'e' in 'alex' were long pressed.
 *
 * Example 2:
 *
 * Input: name = "saeed", typed = "ssaaedd"
 * Output: false
 * Explanation: 'e' must have been pressed twice, but it was not in the typed output.
 *
 * Constraints:
 *
 * - 1 <= name.length, typed.length <= 1000
 *
 * - name and typed consist of only lowercase English letters.
 */
public class Solution0925_LongPressedName_Approach2 {
    public boolean isLongPressedName(String name, String typed) {
        // Initialize pointers for name (i) and typed (j)
        int i = 0, n = name.length(), m = typed.length();

        // Loop through each character in 'typed'
        for (int j = 0; j < m; ++j) {
            // If current chars match, move both pointers
            if (i < n && name.charAt(i) == typed.charAt(j)) {
                ++i;
            } 
            // If no match, check if it's a long-pressed repeat
            else if (j == 0 || typed.charAt(j) != typed.charAt(j - 1)) {
                return false; // Not a valid long-pressed name
            }
        }

        // Check if we've traversed the entire 'name'
        return i == n;
    }
}
