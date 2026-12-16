package leetcode.math_bits.lc_0693_binary_number_with_alternating_bits.java;

// Problem: Binary Number with Alternating Bits
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/binary-number-with-alternating-bits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #693 - Binary Number with Alternating Bits (Easy)
 *
 * Given a positive integer, check whether it has alternating bits: namely, if two adjacent bits will always
 * have different values.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: true
 * Explanation: The binary representation of 5 is: 101
 *
 * Example 2:
 *
 * Input: n = 7
 * Output: false
 * Explanation: The binary representation of 7 is: 111.
 *
 * Example 3:
 *
 * Input: n = 11
 * Output: false
 * Explanation: The binary representation of 11 is: 1011.
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0693_BinaryNumberWithAlternatingBits_Approach1 {
    public boolean hasAlternatingBits(int n) {
        String bits = Integer.toBinaryString(n);
        for (int i = 0; i < bits.length() - 1; i++) {
            if (bits.charAt(i) == bits.charAt(i+1)) {
                return false;
            }
        }
        return true;
    }
}
