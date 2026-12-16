package leetcode.math_bits.lc_3518_smallest_palindromic_rearrangement_ii.java;

// Problem: Smallest Palindromic Rearrangement II
// Approach 3/3: Multinomial coeff || brutly look for every chars permutation and move forward || Must check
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
public class Solution3518_SmallestPalindromicRearrangementIi_Approach3 {
    public String smallestPalindrome(String inputStr, int K) {
        int[] frequency = new int[26];
        for (int i = 0; i < inputStr.length(); i++) {
            char ch = inputStr.charAt(i);
            frequency[ch - 'a']++;
        }
        char mid = 0;
        for (int i = 0; i < 26; i++) {
            if (frequency[i] % 2 == 1) {
                mid = (char) ('a' + i);
                frequency[i]--;
                break;
            }
        }
        int[] halfFreq = new int[26];
        int halfLength = 0;
        for (int i = 0; i < 26; i++) {
            halfFreq[i] = frequency[i] / 2;
            halfLength += halfFreq[i];
        }
        long totalPerms = multinomial(halfFreq);
        if (K > totalPerms) return "";
        StringBuilder firstHalfBuilder = new StringBuilder();
        for (int i = 0; i < halfLength; i++) {
            for (int c = 0; c < 26; c++) {
                if (halfFreq[c] > 0) {
                    halfFreq[c]--;
                    long perms = multinomial(halfFreq);
                    if (perms >= K) {
                        firstHalfBuilder.append((char) ('a' + c));
                        break;
                    } else {
                        K -= perms;
                        halfFreq[c]++;
                    }
                }
            }
        }
        String firstHalf = firstHalfBuilder.toString();
        String revHalf = new StringBuilder(firstHalf).reverse().toString();
        String result;
        if (mid == 0) {
            result = firstHalf + revHalf;
        } else {
            result = firstHalf + mid + revHalf;
        }
        return result;
    }
    
    static long maxK = 1000001;
    
    public long multinomial(int[] counts) {
        int tot = 0;
        for (int cnt : counts) {
            tot += cnt;
        }
        long res = 1;
        for (int i = 0; i < 26; i++) {
            int cnt = counts[i];
            res = res * binom(tot, cnt);
            if (res >= maxK)
                return maxK;
            tot -= cnt;
        }
        return res;
    }
    
    public long binom(int n, int k) {
        if (k > n) return 0;
        if (k > n - k) k = n - k;
        long result = 1;
        for (int i = 1; i <= k; i++) {
            result = result * (n - i + 1) / i;
            if (result >= maxK) return maxK;
        }
        return result;
    }
}
