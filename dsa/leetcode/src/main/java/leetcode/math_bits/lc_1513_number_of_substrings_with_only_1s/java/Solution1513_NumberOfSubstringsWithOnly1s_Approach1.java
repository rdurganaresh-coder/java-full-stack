package leetcode.math_bits.lc_1513_number_of_substrings_with_only_1s.java;

// Problem: Number of Substrings With Only 1s
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-substrings-with-only-1s/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1513 - Number of Substrings With Only 1s (Medium)
 *
 * Given a binary string s, return the number of substrings with all characters 1's. Since the answer may be
 * too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "0110111"
 * Output: 9
 * Explanation: There are 9 substring in total with only 1's characters.
 * "1" -> 5 times.
 * "11" -> 3 times.
 * "111" -> 1 time.
 *
 * Example 2:
 *
 * Input: s = "101"
 * Output: 2
 * Explanation: Substring "1" is shown 2 times in s.
 *
 * Example 3:
 *
 * Input: s = "111111"
 * Output: 21
 * Explanation: Each substring contains only 1's characters.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either '0' or '1'.
 */
public class Solution1513_NumberOfSubstringsWithOnly1s_Approach1 {

    public int numSub(String s) {
        final int MODULO = 1000000007;
        long total = 0;
        int length = s.length();
        long consecutive = 0;
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (c == '0') {
                total += (consecutive * (consecutive + 1)) / 2;
                total %= MODULO;
                consecutive = 0;
            } else {
                consecutive++;
            }
        }
        total += (consecutive * (consecutive + 1)) / 2;
        total %= MODULO;
        return (int) total;
    }
}
