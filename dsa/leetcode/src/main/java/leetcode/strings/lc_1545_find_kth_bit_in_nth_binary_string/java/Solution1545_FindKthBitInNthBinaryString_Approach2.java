package leetcode.strings.lc_1545_find_kth_bit_in_nth_binary_string.java;

// Problem: Find Kth Bit in Nth Binary String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1545 - Find Kth Bit in Nth Binary String (Medium)
 *
 * Given two positive integers n and k, the binary string S_n is formed as follows:
 *
 * - S_1 = "0"
 *
 * - S_i = S_i - 1 + "1" + reverse(invert(S_i - 1)) for i > 1
 *
 * Where + denotes the concatenation operation, reverse(x) returns the reversed string x, and invert(x)
 * inverts all the bits in x (0 changes to 1 and 1 changes to 0).
 *
 * For example, the first four strings in the above sequence are:
 *
 * - S_1 = "0"
 *
 * - S_2 = "011"
 *
 * - S_3 = "0111001"
 *
 * - S_4 = "011100110110001"
 *
 * Return the k^th bit in S_n. It is guaranteed that k is valid for the given n.
 *
 * Example 1:
 *
 * Input: n = 3, k = 1
 * Output: "0"
 * Explanation: S_3 is "0111001".
 * The 1^st bit is "0".
 *
 * Example 2:
 *
 * Input: n = 4, k = 11
 * Output: "1"
 * Explanation: S_4 is "011100110110001".
 * The 11^th bit is "1".
 *
 * Constraints:
 *
 * - 1 <= n <= 20
 *
 * - 1 <= k <= 2^n - 1
 */
public class Solution1545_FindKthBitInNthBinaryString_Approach2 {

    public char findKthBit(int n, int k) {
        // Base case: for S1, return '0'
        if (n == 1) return '0';

        // Calculate the length of Sn
        int len = 1 << n; // Equivalent to 2^n

        // If k is in the first half of the string, recurse with n-1
        if (k < len / 2) {
            return findKthBit(n - 1, k);
        }
        // If k is exactly in the middle, return '1'
        else if (k == len / 2) {
            return '1';
        }
        // If k is in the second half of the string
        else {
            // Find the corresponding bit in the first half and invert it
            char correspondingBit = findKthBit(n - 1, len - k);
            return (correspondingBit == '0') ? '1' : '0';
        }
    }
}
