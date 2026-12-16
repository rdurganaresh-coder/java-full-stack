package leetcode.math_bits.lc_2485_find_the_pivot_integer.java;

// Problem: Find the Pivot Integer
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-the-pivot-integer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2485 - Find the Pivot Integer (Easy)
 *
 * Given a positive integer n, find the pivot integer x such that:
 *
 * - The sum of all elements between 1 and x inclusively equals the sum of all elements between x and n
 * inclusively.
 *
 * Return the pivot integer x. If no such integer exists, return -1. It is guaranteed that there will be at
 * most one pivot index for the given input.
 *
 * Example 1:
 *
 * Input: n = 8
 * Output: 6
 * Explanation: 6 is the pivot integer since: 1 + 2 + 3 + 4 + 5 + 6 = 6 + 7 + 8 = 21.
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 1
 * Explanation: 1 is the pivot integer since: 1 = 1.
 *
 * Example 3:
 *
 * Input: n = 4
 * Output: -1
 * Explanation: It can be proved that no such integer exist.
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution2485_FindThePivotInteger_Approach2 {
    public int pivotInteger(int n) {
        int leftValue = 1;
        int rightValue = n;
        int sumLeft = leftValue;
        int sumRight = rightValue;

        if (n == 1) return n;

        // Iterate until the pointers meet
        while (leftValue < rightValue) {
            // Adjust sums and pointers based on comparison
            if (sumLeft < sumRight) {
                sumLeft += ++leftValue;
            } else {
                sumRight += --rightValue;
            }

            // Check for pivot condition
            if (sumLeft == sumRight && leftValue + 1 == rightValue - 1) {
                return leftValue + 1;
            }
        }

        return -1; // Return -1 if no pivot is found
    }
}
