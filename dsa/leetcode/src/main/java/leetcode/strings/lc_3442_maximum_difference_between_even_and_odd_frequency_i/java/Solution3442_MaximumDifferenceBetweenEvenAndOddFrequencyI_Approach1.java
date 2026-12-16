package leetcode.strings.lc_3442_maximum_difference_between_even_and_odd_frequency_i.java;

// Problem: Maximum Difference Between Even and Odd Frequency I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3442 - Maximum Difference Between Even and Odd Frequency I (Easy)
 *
 * You are given a string s consisting of lowercase English letters.
 *
 * Your task is to find the maximum difference diff = freq(a_1) - freq(a_2) between the frequency of
 * characters a_1 and a_2 in the string such that:
 *
 * - a_1 has an odd frequency in the string.
 *
 * - a_2 has an even frequency in the string.
 *
 * Return this maximum difference.
 *
 * Example 1:
 *
 * Input: s = "aaaaabbc"
 *
 * Output: 3
 *
 * Explanation:
 *
 * - The character 'a' has an odd frequency of 5, and 'b' has an even frequency of 2.
 *
 * - The maximum difference is 5 - 2 = 3.
 *
 * Example 2:
 *
 * Input: s = "abcabcab"
 *
 * Output: 1
 *
 * Explanation:
 *
 * - The character 'a' has an odd frequency of 3, and 'c' has an even frequency of 2.
 *
 * - The maximum difference is 3 - 2 = 1.
 *
 * Constraints:
 *
 * - 3 <= s.length <= 100
 *
 * - s consists only of lowercase English letters.
 *
 * - s contains at least one character with an odd frequency and one with an even frequency.
 */
public class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1 {

    public int maxDifference(String s) {
        Map<Character, Integer> c = new HashMap<>();
        for (char ch : s.toCharArray()) {
            c.put(ch, c.getOrDefault(ch, 0) + 1);
        }
        int maxOdd = 1, minEven = s.length();
        for (int value : c.values()) {
            if (value % 2 == 1) {
                maxOdd = Math.max(maxOdd, value);
            } else {
                minEven = Math.min(minEven, value);
            }
        }
        return maxOdd - minEven;
    }
}
