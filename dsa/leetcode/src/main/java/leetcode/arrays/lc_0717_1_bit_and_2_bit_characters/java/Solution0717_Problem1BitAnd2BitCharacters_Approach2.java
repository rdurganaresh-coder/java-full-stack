package leetcode.arrays.lc_0717_1_bit_and_2_bit_characters.java;

// Problem: 1-bit and 2-bit Characters
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/1-bit-and-2-bit-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #717 - 1-bit and 2-bit Characters (Easy)
 *
 * We have two special characters:
 *
 * - The first character can be represented by one bit 0.
 *
 * - The second character can be represented by two bits (10 or 11).
 *
 * Given a binary array bits that ends with 0, return true if the last character must be a one-bit character.
 *
 * Example 1:
 *
 * Input: bits = [1,0,0]
 * Output: true
 * Explanation: The only way to decode it is two-bit character and one-bit character.
 * So the last character is one-bit character.
 *
 * Example 2:
 *
 * Input: bits = [1,1,1,0]
 * Output: false
 * Explanation: The only way to decode it is two-bit character and two-bit character.
 * So the last character is not one-bit character.
 *
 * Constraints:
 *
 * - 1 <= bits.length <= 1000
 *
 * - bits[i] is either 0 or 1.
 */
public class Solution0717_Problem1BitAnd2BitCharacters_Approach2 {

    public boolean isOneBitCharacter(int[] bits) {
        int i = bits.length - 2;
        while (i >= 0 && bits[i] > 0) {
            i--;
        }
        return (bits.length - i) % 2 == 0;
    }
}
