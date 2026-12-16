package leetcode.trees.lc_1316_distinct_echo_substrings.java;

// Problem: Distinct Echo Substrings
// Approach 2/3: Step by Step explanation Brute Force -> KMP -> Karp Rabin | Karp Rabin | KMP | Beats 88% 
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
public class Solution1316_DistinctEchoSubstrings_Approach2 {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            int lps[] = new int[n - i];
            int idx = 0;

            for (int j = i + 1; j < n; j++) {

                while (idx != 0 &&
                       text.charAt(j) != text.charAt(idx + i)) {
                    idx = lps[idx - 1];
                }

                if (text.charAt(idx + i) == text.charAt(j)) {
                    lps[j - i] = ++idx;
                }

                if ((j - i + 1) % 2 == 0 &&
                    lps[j - i] >= (j - i + 1) / 2) {

                    boolean add = true;

                    for (int x = 0;
                         x < (j - i + 1) / 2;
                         x++) {

                        if (text.charAt(i + x) !=
                            text.charAt(i + (j - i + 1) / 2 + x)) {

                            add = false;
                            break;
                        }
                    }

                    if (add) {
                        set.add(text.substring(i, j + 1));
                    }
                }
            }
        }

        return set.size();
    }
}
