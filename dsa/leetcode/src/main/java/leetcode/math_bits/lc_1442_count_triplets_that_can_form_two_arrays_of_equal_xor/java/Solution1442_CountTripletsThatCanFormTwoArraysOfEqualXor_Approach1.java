package leetcode.math_bits.lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor.java;

// Problem: Count Triplets That Can Form Two Arrays of Equal XOR
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1442 - Count Triplets That Can Form Two Arrays of Equal XOR (Medium)
 *
 * Given an array of integers arr.
 *
 * We want to select three indices i, j and k where (0 <= i < j <= k < arr.length).
 *
 * Let's define a and b as follows:
 *
 * - a = arr[i] ^ arr[i + 1] ^ ... ^ arr[j - 1]
 *
 * - b = arr[j] ^ arr[j + 1] ^ ... ^ arr[k]
 *
 * Note that ^ denotes the bitwise-xor operation.
 *
 * Return the number of triplets (i, j and k) Where a == b.
 *
 * Example 1:
 *
 * Input: arr = [2,3,1,6,7]
 * Output: 4
 * Explanation: The triplets are (0,1,2), (0,2,2), (2,3,4) and (2,4,4)
 *
 * Example 2:
 *
 * Input: arr = [1,1,1,1,1]
 * Output: 10
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 300
 *
 * - 1 <= arr[i] <= 10^8
 */
public class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach1 {

    public int countTriplets(int[] arr) {
        int count = 0;

        // Iterate over each possible starting index i
        for (int start = 0; start < arr.length - 1; ++start) {
            // Initialize XOR value for the subarray from start to mid-1
            int xorA = 0;

            // Iterate over each possible middle index j
            for (int mid = start + 1; mid < arr.length; ++mid) {
                // Update xorA to include arr[mid - 1]
                xorA ^= arr[mid - 1];

                // Initialize XOR value for the subarray from mid to end
                int xorB = 0;

                // Iterate over each possible ending index k (starting from mid)
                for (int end = mid; end < arr.length; ++end) {
                    // Update xorB to include arr[end]
                    xorB ^= arr[end];

                    // found a valid triplet (start, mid, end)
                    if (xorA == xorB) {
                        ++count;
                    }
                }
            }
        }

        return count;
    }
}
