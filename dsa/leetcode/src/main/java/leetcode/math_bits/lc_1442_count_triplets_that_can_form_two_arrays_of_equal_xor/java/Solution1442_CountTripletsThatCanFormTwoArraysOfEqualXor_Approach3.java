package leetcode.math_bits.lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor.java;

// Problem: Count Triplets That Can Form Two Arrays of Equal XOR
// Approach 3/3: Official Editorial #3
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
public class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach3 {

    public int countTriplets(int[] arr) {
        int[] prefixXOR = new int[arr.length + 1];
        prefixXOR[0] = 0;
        System.arraycopy(arr, 0, prefixXOR, 1, arr.length);
        int size = prefixXOR.length;
        int count = 0;

        // Performing XOR operation on the array elements
        for (int i = 1; i < size; ++i) prefixXOR[i] ^= prefixXOR[i - 1];

        // Maps to store counts and totals of XOR values encountered
        HashMap<Integer, Integer> countMap = new HashMap<>();
        HashMap<Integer, Integer> totalMap = new HashMap<>();

        // Iterating through the array
        for (int i = 0; i < size; ++i) {
            // Calculating contribution of current element to the result
            count +=
            countMap.getOrDefault(prefixXOR[i], 0) * (i - 1) -
            totalMap.getOrDefault(prefixXOR[i], 0);

            // Updating total count of current XOR value
            totalMap.put(
                prefixXOR[i],
                totalMap.getOrDefault(prefixXOR[i], 0) + i
            );
            countMap.put(
                prefixXOR[i],
                countMap.getOrDefault(prefixXOR[i], 0) + 1
            );
        }

        return count;
    }
}
