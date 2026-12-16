package leetcode.math_bits.lc_3518_smallest_palindromic_rearrangement_ii.java;

// Problem: Smallest Palindromic Rearrangement II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3518 - Smallest Palindromic Rearrangement II (Hard)
 *
 * You are given a palindromic string s and an integer k.
 *
 * Return the k-th lexicographically smallest palindromic permutation of s. If there are fewer than k
 * distinct palindromic permutations, return an empty string.
 *
 * Note: Different rearrangements that yield the same palindromic string are considered identical and are
 * counted once.
 *
 * Example 1:
 *
 * Input: s = "abba", k = 2
 *
 * Output: "baab"
 *
 * Explanation:
 *
 * - The two distinct palindromic rearrangements of "abba" are "abba" and "baab".
 *
 * - Lexicographically, "abba" comes before "baab". Since k = 2, the output is "baab".
 *
 * Example 2:
 *
 * Input: s = "aa", k = 2
 *
 * Output: ""
 *
 * Explanation:
 *
 * - There is only one palindromic rearrangement: "aa".
 *
 * - The output is an empty string since k = 2 exceeds the number of possible rearrangements.
 *
 * Example 3:
 *
 * Input: s = "bacab", k = 1
 *
 * Output: "abcba"
 *
 * Explanation:
 *
 * - The two distinct palindromic rearrangements of "bacab" are "abcba" and "bacab".
 *
 * - Lexicographically, "abcba" comes before "bacab". Since k = 1, the output is "abcba".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of lowercase English letters.
 *
 * - s is guaranteed to be palindromic.
 *
 * - 1 <= k <= 10^6
 */
public class Solution3518_SmallestPalindromicRearrangementIi_Approach1 {

    private long comb(long n, long m, long k) {
        long res = 1;
        m = Math.min(m, n - m);

        for (long i = 1; i <= m; i++) {
            res = (res * (n - i + 1)) / i;
            if (res > k) {
                return k + 1;
            }
        }
        return res;
    }

    private long permutations(int rem, int[] bucket, long k) {
        long ways = 1;
        for (int i = 0; i < 26; i++) {
            if (bucket[i] == 0) {
                continue;
            }

            ways *= comb(rem, bucket[i], k);
            if (ways > k) {
                break;
            }
            rem -= bucket[i];
        }
        return ways;
    }

    public String smallestPalindrome(String s, long k) {
        int partition = s.length() / 2;
        int[] bucket = new int[26];

        for (int i = 0; i < partition; i++) {
            bucket[s.charAt(i) - 97] += 1;
        }

        if (k > permutations(partition, bucket, k)) {
            return "";
        }

        StringBuilder left = new StringBuilder();
        long startIndex = 1;

        for (int pos = 0; pos < partition; pos++) {
            for (int i = 0; i < 26; i++) {
                if (bucket[i] == 0) {
                    continue;
                }

                bucket[i] -= 1;

                long ways = permutations(partition - pos - 1, bucket, k);
                if (startIndex + ways > k) {
                    left.append((char) (i + 97));
                    break;
                }

                bucket[i] += 1;
                startIndex += ways;
            }
        }

        if (left.length() < partition) {
            return "";
        }

        if (s.length() % 2 != 0) {
            left.append(s.charAt(partition));
        }

        for (int i = partition - 1; i >= 0; i--) {
            left.append(left.charAt(i));
        }

        return left.toString();
    }
}
