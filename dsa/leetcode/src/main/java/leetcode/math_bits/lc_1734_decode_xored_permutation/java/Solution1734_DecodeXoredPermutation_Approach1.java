package leetcode.math_bits.lc_1734_decode_xored_permutation.java;

// Problem: Decode XORed Permutation
// Approach 1/2: 🍒 Psst, Senpai... XOR Knows the First Number! (๑>◡<๑) 
// Source: https://leetcode.com/problems/decode-xored-permutation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1734 - Decode XORed Permutation (Medium)
 *
 * There is an integer array perm that is a permutation of the first n positive integers, where n is always odd.
 *
 * It was encoded into another integer array encoded of length n - 1, such that encoded[i] = perm[i] XOR
 * perm[i + 1]. For example, if perm = [1,3,2], then encoded = [2,1].
 *
 * Given the encoded array, return the original array perm. It is guaranteed that the answer exists and is
 * unique.
 *
 * Example 1:
 *
 * Input: encoded = [3,1]
 * Output: [1,2,3]
 * Explanation: If perm = [1,2,3], then encoded = [1 XOR 2,2 XOR 3] = [3,1]
 *
 * Example 2:
 *
 * Input: encoded = [6,5,4,6]
 * Output: [2,4,1,5,3]
 *
 * Constraints:
 *
 * - 3 <= n < 10^5
 *
 * - n is odd.
 *
 * - encoded.length == n - 1
 */
public class Solution1734_DecodeXoredPermutation_Approach1 {
  public int[] decode(int[] encoded) {
    int n = encoded.length + 1;
    int full = 0, tail = 0;

    for (int i = 1; i <= n; i++) full ^= i;
    for (int i = 1; i < n - 1; i += 2) tail ^= encoded[i];

    int[] perm = new int[n];
    perm[0] = full ^ tail;

    for (int i = 0; i < n - 1; i++) {
      perm[i + 1] = perm[i] ^ encoded[i];
    }

    return perm;
  }
}
