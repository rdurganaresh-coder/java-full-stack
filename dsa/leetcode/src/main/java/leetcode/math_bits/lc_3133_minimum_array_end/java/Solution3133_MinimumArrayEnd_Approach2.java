package leetcode.math_bits.lc_3133_minimum_array_end.java;

// Problem: Minimum Array End
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/minimum-array-end/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3133 - Minimum Array End (Medium)
 *
 * You are given two integers n and x. You have to construct an array of positive integers nums of size n
 * where for every 0 <= i < n - 1, nums[i + 1] is greater than nums[i], and the result of the bitwise AND
 * operation between all elements of nums is x.
 *
 * Return the minimum possible value of nums[n - 1].
 *
 * Example 1:
 *
 * Input: n = 3, x = 4
 *
 * Output: 6
 *
 * Explanation:
 *
 * nums can be [4,5,6] and its last element is 6.
 *
 * Example 2:
 *
 * Input: n = 2, x = 7
 *
 * Output: 15
 *
 * Explanation:
 *
 * nums can be [7,15] and its last element is 15.
 *
 * Constraints:
 *
 * - 1 <= n, x <= 10^8
 */
public class Solution3133_MinimumArrayEnd_Approach2 {

    public long minEnd(int n, int x) {
        long result = 0, bit;
        // Reducing n by 1 to exclude x from the iteration
        --n;

        // Step 1: Initialize vectors to hold the binary representation of x and n-1
        int[] binaryX = new int[64]; // Binary representation of x
        int[] binaryN = new int[64]; // Binary representation of n-1

        long longX = x; // Convert x to long for 64-bit manipulation
        long longN = n; // Convert n-1 to long for 64-bit manipulation

        // Step 2: Build binary representations of x and n-1
        for (int i = 0; i < 64; ++i) {
            bit = (longX >> i) & 1; // Extract i-th bit of x
            binaryX[i] = (int) bit;

            bit = (longN >> i) & 1; // Extract i-th bit of n-1
            binaryN[i] = (int) bit;
        }

        int posX = 0, posN = 0;

        // Step 3: Combine binary representation of x and n-1
        while (posX < 64) {
            // Traverse binaryX until we find a 0 bit
            while (binaryX[posX] != 0 && posX < 64) {
                ++posX;
            }
            // Copy bits from binaryN (n-1) into binaryX (x) starting from the first 0
            binaryX[posX] = binaryN[posN];
            ++posX;
            ++posN;
        }

        // Step 4: Rebuild the final result from the combined binary representation
        for (int i = 0; i < 64; ++i) {
            if (binaryX[i] == 1) {
                // convert binary bit to decimal value
                result += Math.pow(2, i);
            }
        }

        return result;
    }
}
