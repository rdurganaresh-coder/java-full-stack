package leetcode.strings.lc_0686_repeated_string_match.java;

// Problem: Repeated String Match
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/repeated-string-match/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #686 - Repeated String Match (Medium)
 *
 * You are given two strings a and b consisting of lowercase English letters.
 *
 * Return the minimum number of times you should repeat string a so that string b is a substring of it. If
 * it is impossible for b to be a substring of a after repeating it, return -1.
 *
 * Note: string "abc" repeated 0 times is "", repeated 1 time is "abc" and repeated 2 times is "abcabc".
 *
 * A subarray is a contiguous sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: a = "abcd", b = "cdabcdab"
 * Output: 3
 * Explanation: We return 3 because by repeating a three times "abcdabcdabcd", b is a substring of it.
 *
 * Example 2:
 *
 * Input: a = "a", b = "aa"
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 10^4
 *
 * - a and b consist of lowercase English letters.
 */
public class Solution0686_RepeatedStringMatch_Approach3 {
    public int repeatedStringMatch(String a, String b) {
        StringBuilder repeatA = new StringBuilder(a);
        int count = 1;

        while (repeatA.length() < b.length()) {
            repeatA.append(a);
            count++;
            if (repeatA.toString().contains(b)) return count;
        }

        // Check with one more repetition
        repeatA.append(a);
        count++;
        if (repeatA.toString().contains(b)) return count;

        return -1;
    }
}
