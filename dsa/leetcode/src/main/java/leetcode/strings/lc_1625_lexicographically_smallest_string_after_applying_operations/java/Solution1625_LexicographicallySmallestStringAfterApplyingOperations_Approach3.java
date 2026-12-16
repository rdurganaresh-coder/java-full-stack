package leetcode.strings.lc_1625_lexicographically_smallest_string_after_applying_operations.java;

// Problem: Lexicographically Smallest String After Applying Operations
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/lexicographically-smallest-string-after-applying-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1625 - Lexicographically Smallest String After Applying Operations (Medium)
 *
 * You are given a string s of even length consisting of digits from 0 to 9, and two integers a and b.
 *
 * You can apply either of the following two operations any number of times and in any order on s:
 *
 * - Add a to all odd indices of s (0-indexed). Digits post 9 are cycled back to 0. For example, if s =
 * "3456" and a = 5, s becomes "3951".
 *
 * - Rotate s to the right by b positions. For example, if s = "3456" and b = 1, s becomes "6345".
 *
 * Return the lexicographically smallest string you can obtain by applying the above operations any number
 * of times on s.
 *
 * A string a is lexicographically smaller than a string b (of the same length) if in the first position
 * where a and b differ, string a has a letter that appears earlier in the alphabet than the corresponding
 * letter in b. For example, "0158" is lexicographically smaller than "0190" because the first position they
 * differ is at the third letter, and '5' comes before '9'.
 *
 * Example 1:
 *
 * Input: s = "5525", a = 9, b = 2
 * Output: "2050"
 * Explanation: We can apply the following operations:
 * Start:  "5525"
 * Rotate: "2555"
 * Add:    "2454"
 * Add:    "2353"
 * Rotate: "5323"
 * Add:    "5222"
 * Add:    "5121"
 * Rotate: "2151"
 * Add:    "2050"
 * There is no way to obtain a string that is lexicographically smaller than "2050".
 *
 * Example 2:
 *
 * Input: s = "74", a = 5, b = 1
 * Output: "24"
 * Explanation: We can apply the following operations:
 * Start:  "74"
 * Rotate: "47"
 * Add:    "42"
 * Rotate: "24"
 * There is no way to obtain a string that is lexicographically smaller than "24".
 *
 * Example 3:
 *
 * Input: s = "0011", a = 4, b = 2
 * Output: "0011"
 * Explanation: There are no sequence of operations that will give us a lexicographically smaller string
 * than "0011".
 *
 * Constraints:
 *
 * - 2 <= s.length <= 100
 *
 * - s.length is even.
 *
 * - s consists of digits from 0 to 9 only.
 *
 * - 1 <= a <= 9
 *
 * - 1 <= b <= s.length - 1
 */
public class Solution1625_LexicographicallySmallestStringAfterApplyingOperations_Approach3 {

    public String findLexSmallestString(String s, int a, int b) {
        int n = s.length();
        String res = s;
        s = s + s;
        int g = gcd(b, n);

        for (int i = 0; i < n; i += g) {
            char[] t = s.substring(i, i + n).toCharArray();
            add(t, n, a, 1);
            if (b % 2 != 0) {
                add(t, n, a, 0);
            }
            String tStr = new String(t);
            if (tStr.compareTo(res) < 0) {
                res = tStr;
            }
        }
        return res;
    }

    public void add(char[] t, int n, int a, int start) {
        int minVal = 10;
        int times = 0;
        for (int i = 0; i < 10; i++) {
            int added = ((t[start] - '0') + i * a) % 10;
            if (added < minVal) {
                minVal = added;
                times = i;
            }
        }
        for (int i = start; i < n; i += 2) {
            t[i] = (char) ('0' + (((t[i] - '0') + times * a) % 10));
        }
    }

    public int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }
}
