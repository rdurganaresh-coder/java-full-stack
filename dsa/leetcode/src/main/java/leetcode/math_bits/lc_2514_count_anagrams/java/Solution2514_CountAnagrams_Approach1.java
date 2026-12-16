package leetcode.math_bits.lc_2514_count_anagrams.java;

// Problem: Count Anagrams
// Approach 1/2: Best Solution for Arrays, DP, String 🚀 in C++, Python and Java || 100% working
// Source: https://leetcode.com/problems/count-anagrams/

import java.util.*;

Code
/**
 * [PROBLEM STATEMENT]
 * #2514 - Count Anagrams (Hard)
 *
 * You are given a string s containing one or more words. Every consecutive pair of words is separated by a
 * single space ' '.
 *
 * A string t is an anagram of string s if the i^th word of t is a permutation of the i^th word of s.
 *
 * - For example, "acb dfe" is an anagram of "abc def", but "def cab" and "adc bef" are not.
 *
 * Return the number of distinct anagrams of s. Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "too hot"
 * Output: 18
 * Explanation: Some of the anagrams of the given string are "too hot", "oot hot", "oto toh", "too toh", and
 * "too oht".
 *
 * Example 2:
 *
 * Input: s = "aa"
 * Output: 1
 * Explanation: There is only one anagram possible for the given string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters and spaces ' '.
 *
 * - There is single space between consecutive words.
 */
public class Solution2514_CountAnagrams_Approach1 {
    public int countAnagrams(String s) {
        long MOD = 1_000_000_007;
        String[] words = s.split(" ");
        int maxLen = 0;
        for (String word : words) {
            maxLen = Math.max(maxLen, word.length());
        }
        
        long[] fact = new long[maxLen + 1];
        fact[0] = 1;
        for (int i = 1; i <= maxLen; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        
        long ans = 1;
        for (String word : words) {
            long count = fact[word.length()];
            int[] freq = new int[26];
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }
            for (int f : freq) {
                if (f > 1) count = count * modInverse(fact[f], MOD) % MOD;
            }
            ans = ans * count % MOD;
        }
        return (int) ans;
    }
    
    private long modInverse(long x, long mod) {
        long res = 1, pow = mod - 2;
        while (pow > 0) {
            if ((pow & 1) == 1) res = res * x % mod;
            x = x * x % mod;
            pow >>= 1;
        }
        return res;
    }
}
