package leetcode.math_bits.lc_2514_count_anagrams.java;

// Problem: Count Anagrams
// Approach 2/2: 🚀Most Optimal O(N+K) Maths Solution || Cpp | Java | Python Code | With crystal-clear explanation ✨✨
// Source: https://leetcode.com/problems/count-anagrams/

import java.util.*;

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
public class Solution2514_CountAnagrams_Approach2 {
    static final int MOD = 1_000_000_007;
    static final int MAX = 100_005;  // Adjust based on constraints
    static long[] fact = new long[MAX];
    static long[] invFact = new long[MAX];

    // Static block to precompute factorials and inverse factorials
    static {
        fact[0] = invFact[0] = 1;
        for (int i = 1; i < MAX; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        invFact[MAX - 1] = modInverse(fact[MAX - 1], MOD);
        for (int i = MAX - 2; i >= 1; i--) {
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
        }
    }

    public int countAnagrams(String s) {
        String[] words = s.split(" ");
        long result = 1;

        for (String word : words) {
            int[] freq = new int[26];
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }

            long total = fact[word.length()];
            for (int count : freq) {
                if (count > 1) {
                    total = (total * invFact[count]) % MOD;
                }
            }
            result = (result * total) % MOD;
        }

        return (int) result;
    }

    // Modular inverse using Fermat's little theorem
    private static long modInverse(long a, int mod) {
        return power(a, mod - 2, mod);
    }

    // Fast exponentiation
    private static long power(long base, long exp, int mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1)
                res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
