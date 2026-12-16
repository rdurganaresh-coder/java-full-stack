package leetcode.math_bits.lc_0461_hamming_distance.java;

// Problem: Hamming Distance
// Approach 1/1: Bitwise Compare | Beats 100% | O(log N) | Python + Java
// Source: https://leetcode.com/problems/hamming-distance/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #461 - Hamming Distance (Easy)
 *
 * The Hamming distance between two integers is the number of positions at which the corresponding bits are
 * different.
 *
 * Given two integers x and y, return the Hamming distance between them.
 *
 * Example 1:
 *
 * Input: x = 1, y = 4
 * Output: 2
 * Explanation:
 * 1   (0 0 0 1)
 * 4   (0 1 0 0)
 *
 * The above arrows point to positions where the corresponding bits are different.
 *
 * Example 2:
 *
 * Input: x = 3, y = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 0 <= x, y <= 2^31 - 1
 *
 * Note: This question is the same as  2220: Minimum Bit Flips to Convert Number.
 */
public class Solution0461_HammingDistance {
    public int hammingDistance(int x, int y) {
        int count = 0;
        
        
        if (x == y)
            return count;
        
        
        while (x > 0 || y > 0) {
            int xBit = 0;
            int yBit = 0;
            
            
            if (x > 0) {
                xBit = x % 2;
                x = Math.floorDiv(x, 2);
            }
            
            
            if (y > 0) {
                yBit = y % 2;
                y = Math.floorDiv(y, 2);
            }
            
            
            if (xBit != yBit)
                count++;
        }
        
        
        return count;
    }
}
