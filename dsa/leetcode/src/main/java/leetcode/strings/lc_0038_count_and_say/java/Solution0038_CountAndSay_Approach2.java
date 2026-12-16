package leetcode.strings.lc_0038_count_and_say.java;

// Problem: Count and Say
// Approach 2/3: 🔥BEATS 💯%🎯 | 2 : Approach For loop & REC|✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PY | DART
// Source: https://leetcode.com/problems/count-and-say/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #38 - Count and Say (Medium)
 *
 * The count-and-say sequence is a sequence of digit strings defined by the recursive formula:
 *
 * - countAndSay(1) = "1"
 *
 * - countAndSay(n) is the run-length encoding of countAndSay(n - 1).
 *
 * Run-length encoding (RLE) is a string compression method that works by replacing each maximal group of
 * consecutive identical characters with the concatenation of the length of the group followed by the
 * character itself. For example, to compress the string "3322251" we replace "33" with "23", replace "222"
 * with "32", replace "5" with "15", and replace "1" with "11". Thus the compressed string becomes
 * "23321511".
 *
 * Given a positive integer n, return the n^th element of the count-and-say sequence.
 *
 * Example 1:
 *
 * Input: n = 4
 *
 * Output: "1211"
 *
 * Explanation:
 *
 * countAndSay(1) = "1"
 * countAndSay(2) = RLE of "1" = "11"
 * countAndSay(3) = RLE of "11" = "21"
 * countAndSay(4) = RLE of "21" = "1211"
 *
 * Example 2:
 *
 * Input: n = 1
 *
 * Output: "1"
 *
 * Explanation:
 *
 * This is the base case.
 *
 * Constraints:
 *
 * - 1 <= n <= 30
 *
 * Follow up: Could you solve it iteratively?
 */
public class Solution0038_CountAndSay_Approach2 {
    public String countAndSay(int n) {
        String result = "1";
        for (int i = 1; i < n; i++) {
            result = describe(result);
        }
        return result;
    }

    private String describe(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }

        sb.append(count).append(s.charAt(s.length() - 1));
        return sb.toString();
    }
}
