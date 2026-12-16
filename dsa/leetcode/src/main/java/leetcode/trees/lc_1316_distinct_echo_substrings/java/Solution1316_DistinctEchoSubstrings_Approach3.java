package leetcode.trees.lc_1316_distinct_echo_substrings.java;

// Problem: Distinct Echo Substrings
// Approach 3/3: From brute force to rolling hash technique , just one line change , withe easy concept.
// Source: https://leetcode.com/problems/distinct-echo-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1316 - Distinct Echo Substrings (Hard)
 *
 * Return the number of distinct non-empty substrings of text that can be written as the concatenation of
 * some string with itself (i.e. it can be written as a + a where a is some string).
 *
 * Example 1:
 *
 * Input: text = "abcabcabc"
 * Output: 3
 * Explanation: The 3 substrings are "abcabc", "bcabca" and "cabcab".
 *
 * Example 2:
 *
 * Input: text = "leetcodeleetcode"
 * Output: 2
 * Explanation: The 2 substrings are "ee" and "leetcodeleetcode".
 *
 * Constraints:
 *
 * - 1 <= text.length <= 2000
 *
 * - text has only lowercase English letters.
 */
public class Solution1316_DistinctEchoSubstrings_Approach3 {
    public int distinctEchoSubstrings(String text)
    {
        int count = 0;

        long base = 131;
        long mod = (long) 1e9 + 7;

        Set<Long> seen = new HashSet<>();

        int n = text.length();
        long[] pow = new long[n + 1];
        long[] pref = new long[n + 1];
        pow[0] = 1;
        pref[0] = 0;
        for (int i = 0; i < n; i++)
        {
            pow[i + 1] = (pow[i] * base) % mod;
            pref[i + 1] = (pref[i] + (pow[i] * text.charAt(i))) % mod;
        }

        for (int i = 0; i < text.length(); i++)
        {
            for (int len = 1; len < text.length(); len++)
            {
                int startIndex = i + len;
                int endIndex = (2 * len) + i;
                if (startIndex <= text.length() && endIndex <= text.length())
                {

                    long firstHash = (((pref[startIndex] - pref[i] + mod) % mod) * pow[n - i]) % mod; //in brute force you would be calling substring(i , startIndex) --> O(N)
                    long secondHash = (((pref[endIndex] - pref[startIndex] + mod) % mod) * pow[n - startIndex]) % mod; //in brute force you would be calling substring(startIndex , endIndex) and then equate both , instead of that use rolling hash and equate both hashes in O(1).

                    if (firstHash == secondHash && !seen.contains(firstHash))
                    {
                        count++;
                        seen.add(firstHash);
                    }
                }
            }
        }
        return count;
    }
}
