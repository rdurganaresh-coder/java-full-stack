package leetcode.two_pointers.lc_2516_take_k_of_each_character_from_left_and_right.java;

// Problem: Take K of Each Character From Left and Right
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2516 - Take K of Each Character From Left and Right (Medium)
 *
 * You are given a string s consisting of the characters 'a', 'b', and 'c' and a non-negative integer k.
 * Each minute, you may take either the leftmost character of s, or the rightmost character of s.
 *
 * Return the minimum number of minutes needed for you to take at least k of each character, or return -1 if
 * it is not possible to take k of each character.
 *
 * Example 1:
 *
 * Input: s = "aabaaaacaabc", k = 2
 * Output: 8
 * Explanation:
 * Take three characters from the left of s. You now have two 'a' characters, and one 'b' character.
 * Take five characters from the right of s. You now have four 'a' characters, two 'b' characters, and two
 * 'c' characters.
 * A total of 3 + 5 = 8 minutes is needed.
 * It can be proven that 8 is the minimum number of minutes needed.
 *
 * Example 2:
 *
 * Input: s = "a", k = 1
 * Output: -1
 * Explanation: It is not possible to take one 'b' or 'c' so return -1.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only the letters 'a', 'b', and 'c'.
 *
 * - 0 <= k <= s.length
 */
public class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1 {

    int minMinutes = Integer.MAX_VALUE;

    public int takeCharacters(String s, int k) {
        if (k == 0) return 0;
        int[] count = new int[3];
        solve(s, k, 0, s.length() - 1, count, 0);
        return minMinutes == Integer.MAX_VALUE ? -1 : minMinutes;
    }

    private void solve(
        String s,
        int k,
        int left,
        int right,
        int[] count,
        int minutes
    ) {
        // Base case: check if we have k of each character
        if (count[0] >= k && count[1] >= k && count[2] >= k) {
            minMinutes = Math.min(minMinutes, minutes);
            return;
        }

        // If we can't take more characters
        if (left > right) return;

        // Take from left
        int[] leftCount = count.clone();
        leftCount[s.charAt(left) - 'a']++;
        solve(s, k, left + 1, right, leftCount, minutes + 1);

        // Take from right
        int[] rightCount = count.clone();
        rightCount[s.charAt(right) - 'a']++;
        solve(s, k, left, right - 1, rightCount, minutes + 1);
    }
}
