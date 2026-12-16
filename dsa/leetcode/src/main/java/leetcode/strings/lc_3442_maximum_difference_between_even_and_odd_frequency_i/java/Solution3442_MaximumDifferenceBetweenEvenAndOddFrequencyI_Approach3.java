package leetcode.strings.lc_3442_maximum_difference_between_even_and_odd_frequency_i.java;

// Problem: Maximum Difference Between Even and Odd Frequency I
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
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
public class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3 {
    public int maxDifference(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int odd = 0;
        int even = s.length();
        for (int n : freq) {
            if ((n & 1) == 1) {
                odd = Math.max(odd, n);
            } else if (n != 0) {
                even = Math.min(even, n);
            }
        }

        return odd - even;
    }
}
