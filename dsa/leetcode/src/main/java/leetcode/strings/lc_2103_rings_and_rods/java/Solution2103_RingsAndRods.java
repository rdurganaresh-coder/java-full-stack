package leetcode.strings.lc_2103_rings_and_rods.java;

// Problem: Rings and Rods
// Approach 1/1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/rings-and-rods/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2103 - Rings and Rods (Easy)
 *
 * There are n rings and each ring is either red, green, or blue. The rings are distributed across ten rods
 * labeled from 0 to 9.
 *
 * You are given a string rings of length 2n that describes the n rings that are placed onto the rods. Every
 * two characters in rings forms a color-position pair that is used to describe each ring where:
 *
 * - The first character of the i^th pair denotes the i^th ring's color ('R', 'G', 'B').
 *
 * - The second character of the i^th pair denotes the rod that the i^th ring is placed on ('0' to '9').
 *
 * For example, "R3G2B1" describes n == 3 rings: a red ring placed onto the rod labeled 3, a green ring
 * placed onto the rod labeled 2, and a blue ring placed onto the rod labeled 1.
 *
 * Return the number of rods that have all three colors of rings on them.
 *
 * Example 1:
 *
 * Input: rings = "B0B6G0R6R0R6G9"
 * Output: 1
 * Explanation:
 * - The rod labeled 0 holds 3 rings with all colors: red, green, and blue.
 * - The rod labeled 6 holds 3 rings, but it only has red and blue.
 * - The rod labeled 9 holds only a green ring.
 * Thus, the number of rods with all three colors is 1.
 *
 * Example 2:
 *
 * Input: rings = "B0R0G0R9R0B0G0"
 * Output: 1
 * Explanation:
 * - The rod labeled 0 holds 6 rings with all colors: red, green, and blue.
 * - The rod labeled 9 holds only a red ring.
 * Thus, the number of rods with all three colors is 1.
 *
 * Example 3:
 *
 * Input: rings = "G4"
 * Output: 0
 * Explanation:
 * Only one ring is given. Thus, no rods have all three colors.
 *
 * Constraints:
 *
 * - rings.length == 2 * n
 *
 * - 1 <= n <= 100
 *
 * - rings[i] where i is even is either 'R', 'G', or 'B' (0-indexed).
 *
 * - rings[i] where i is odd is a digit from '0' to '9' (0-indexed).
 */
public class Solution2103_RingsAndRods {
    public int countPoints(String rings) {
        // 1. Initialize an array to store color info for each rod (0-9)
        //    Each rod will have a bitmask to represent its colors
        int[] masks = new int[10];

        // 2. Get the length of the input string
        int n = rings.length();

        // 3. Iterate through the string, processing two characters at a time
        //    (color and rod number)
        for (int i = 0; i < n; i += 2) {
            // 4. Extract the color of the ring
            char color = rings.charAt(i);

            // 5. Extract the rod number and convert it from char to integer
            int rod = rings.charAt(i + 1) - '0';

            // 6. Determine the bitmask value based on the color
            int maskValue = 0;
            if (color == 'R') {
                maskValue = 1;  // Red is represented by the 1st bit (001)
            } else if (color == 'G') {
                maskValue = 2;  // Green is represented by the 2nd bit (010)
            } else if (color == 'B') {
                maskValue = 4;  // Blue is represented by the 3rd bit (100)
            }

            // 7. Update the rod's mask by setting the corresponding color bit
            //    The |= operator performs a bitwise OR and assignment
            masks[rod] |= maskValue;
        }

        // 8. Count the number of rods that have all three colors (R, G, and B)
        int count = 0;
        for (int i = 0; i < 10; i++) {
            // 9. Check if the rod's mask is equal to 7 (1 + 2 + 4 = 7, meaning all 3 bits are set)
            if (masks[i] == 7) {
                count++; // Increment the count if all three colors are present
            }
        }

        // 10. Return the total count of rods with all three colors
        return count;
    }
}
