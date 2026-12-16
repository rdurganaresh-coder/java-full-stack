package leetcode.arrays.lc_0954_array_of_doubled_pairs.java;

// Problem: Array of Doubled Pairs
// Approach 2/2: 🧮 Match the Math: Pair Each with Its Double
// Source: https://leetcode.com/problems/array-of-doubled-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #954 - Array of Doubled Pairs (Medium)
 *
 * Given an integer array of even length arr, return true if it is possible to reorder arr such that arr[2 *
 * i + 1] = 2 * arr[2 * i] for every 0 <= i < len(arr) / 2, or false otherwise.
 *
 * Example 1:
 *
 * Input: arr = [3,1,3,6]
 * Output: false
 *
 * Example 2:
 *
 * Input: arr = [2,1,2,6]
 * Output: false
 *
 * Example 3:
 *
 * Input: arr = [4,-2,2,-4]
 * Output: true
 * Explanation: We can take two groups, [-2,-4] and [2,4] to form [-2,-4,2,4] or [2,4,-2,-4].
 *
 * Constraints:
 *
 * - 2 <= arr.length <= 3 * 10^4
 *
 * - arr.length is even.
 *
 * - -10^5 <= arr[i] <= 10^5
 */
public class Solution0954_ArrayOfDoubledPairs_Approach2 {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : arr) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // Sort by absolute value
        Arrays.sort(arr, (a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));

        for (int x : arr) {
            if (count.get(x) == 0) continue;

            int doubleX = 2 * x;
            if (count.getOrDefault(doubleX, 0) == 0) return false;

            count.put(x, count.get(x) - 1);
            count.put(doubleX, count.get(doubleX) - 1);
        }

        return true;
    }
}
