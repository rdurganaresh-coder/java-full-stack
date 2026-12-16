package leetcode.math_bits.lc_0190_reverse_bits.java;

// Problem: Reverse Bits
// Approach 2/3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
// Source: https://leetcode.com/problems/reverse-bits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #190 - Reverse Bits (Easy)
 *
 * Reverse bits of a given 32 bits signed integer.
 *
 * Example 1:
 *
 * Input: n = 43261596
 *
 * Output: 964176192
 *
 * Explanation:
 *
 * Integer |
 * Binary |
 *
 * 43261596 |
 * 00000010100101000001111010011100 |
 *
 * 964176192 |
 * 00111001011110000010100101000000 |
 *
 * Example 2:
 *
 * Input: n = 2147483644
 *
 * Output: 1073741822
 *
 * Explanation:
 *
 * Integer |
 * Binary |
 *
 * 2147483644 |
 * 01111111111111111111111111111100 |
 *
 * 1073741822 |
 * 00111111111111111111111111111110 |
 *
 * Constraints:
 *
 * - 0 <= n <= 2^31 - 2
 *
 * - n is even.
 *
 * Follow up: If this function is called many times, how would you optimize it?
 */
public class Solution0190_ReverseBits_Approach2 {
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int bit = n & 1;          // Extract the least significant bit
            result = (result << 1) | bit; // Append the bit to the result
            n = n >>> 1;             // Unsigned right-shift
        }
        return result;
    }
}
