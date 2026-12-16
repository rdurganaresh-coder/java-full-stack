package leetcode.arrays.lc_1497_check_if_array_pairs_are_divisible_by_k.java;

// Problem: Check If Array Pairs Are Divisible by k
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1497 - Check If Array Pairs Are Divisible by k (Medium)
 *
 * Given an array of integers arr of even length n and an integer k.
 *
 * We want to divide the array into exactly n / 2 pairs such that the sum of each pair is divisible by k.
 *
 * Return true If you can find a way to do that or false otherwise.
 *
 * Example 1:
 *
 * Input: arr = [1,2,3,4,5,10,6,7,8,9], k = 5
 * Output: true
 * Explanation: Pairs are (1,9),(2,8),(3,7),(4,6) and (5,10).
 *
 * Example 2:
 *
 * Input: arr = [1,2,3,4,5,6], k = 7
 * Output: true
 * Explanation: Pairs are (1,6),(2,5) and(3,4).
 *
 * Example 3:
 *
 * Input: arr = [1,2,3,4,5,6], k = 10
 * Output: false
 * Explanation: You can try all possible pairs to see that there is no way to divide arr into 3 pairs each
 * with sum divisible by 10.
 *
 * Constraints:
 *
 * - arr.length == n
 *
 * - 1 <= n <= 10^5
 *
 * - n is even.
 *
 * - -10^9 <= arr[i] <= 10^9
 *
 * - 1 <= k <= 10^5
 */
public class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2 {

    // Custom comparator to sort based on mod values.
    private class Comparator implements java.util.Comparator<Integer> {

        private int k;

        public Comparator(int k) {
            this.k = k;
        }

        public int compare(Integer i, Integer j) {
            return ((k + (i % k)) % k) - ((k + (j % k)) % k);
        }
    }

    public boolean canArrange(int[] arr, int k) {
        Integer[] array = new Integer[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            array[i] = arr[i];
        }

        Arrays.sort(array, new Comparator(k));

        // Assign the pairs with modulo 0 first.
        int start = 0, end = array.length - 1;
        while (start < end) {
            if (array[start] % k != 0) break;
            if (array[start + 1] % k != 0) return false;
            start = start + 2;
        }

        // Now, pick one element from the beginning and one element from the end.
        while (start < end) {
            if ((array[start] + array[end]) % k != 0) return false;
            start++;
            end--;
        }
        return true;
    }
}
