package leetcode.math_bits.lc_2485_find_the_pivot_integer.java;

// Problem: Find the Pivot Integer
// Approach 3/3: Official Editorial #3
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
public class Solution2485_FindThePivotInteger_Approach3 {
    public int pivotInteger(int n) {
        // Initialize left and right pointers for binary search
        int left = 1, right = n;
        
        // Calculate the total sum of the sequence
        int totalSum = n * (n + 1) / 2;

        // Binary search for the pivot point
        while (left < right) {
            // Calculate the mid-point
            int mid = (left + right) / 2;

            // Check if the difference between the square of mid and the total sum is negative
            if (mid * mid - totalSum < 0) {
                left = mid + 1; // Adjust the left bound if the sum is smaller
            } else {
                right = mid; // Adjust the right bound if the sum is equal or greater
            }
        }

        // Check if the square of the left pointer minus the total sum is zero
        if (left * left - totalSum == 0) {
            return left;
        } else {
            return -1;
        }
    }
}
