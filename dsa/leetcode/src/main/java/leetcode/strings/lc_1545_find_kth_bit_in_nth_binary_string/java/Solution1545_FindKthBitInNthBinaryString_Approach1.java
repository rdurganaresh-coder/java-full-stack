package leetcode.strings.lc_1545_find_kth_bit_in_nth_binary_string.java;

// Problem: Find Kth Bit in Nth Binary String
// Approach 1/3: Official Editorial #1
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
public class Solution1545_FindKthBitInNthBinaryString_Approach1 {

    public char findKthBit(int n, int k) {
        StringBuilder sequence = new StringBuilder("0");

        // Generate sequence until we have enough elements or reach nth iteration
        for (int i = 1; i < n && k > sequence.length(); ++i) {
            sequence.append('1');

            // Append the inverted and reversed part of the existing sequence
            for (int j = sequence.length() - 2; j >= 0; --j) {
                char invertedBit = (sequence.charAt(j) == '1') ? '0' : '1';
                sequence.append(invertedBit);
            }
        }

        // Return the kth bit
        return sequence.charAt(k - 1);
    }
}
