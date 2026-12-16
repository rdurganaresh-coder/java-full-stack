package leetcode.arrays.lc_1200_minimum_absolute_difference.java;

// Problem: Minimum Absolute Difference
// Approach 2/3: Optimized Sorting Approach with Simulation | O(NlogN) | O(1)
// Source: https://leetcode.com/problems/minimum-absolute-difference/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1200 - Minimum Absolute Difference (Easy)
 *
 * Given an array of distinct integers arr, find all pairs of elements with the minimum absolute difference
 * of any two elements.
 *
 * Return a list of pairs in ascending order(with respect to pairs), each pair [a, b] follows
 *
 * - a, b are from arr
 *
 * - a < b
 *
 * - b - a equals to the minimum absolute difference of any two elements in arr
 *
 * Example 1:
 *
 * Input: arr = [4,2,1,3]
 * Output: [[1,2],[2,3],[3,4]]
 * Explanation: The minimum absolute difference is 1. List all pairs with difference equal to 1 in ascending
 * order.
 *
 * Example 2:
 *
 * Input: arr = [1,3,6,10,15]
 * Output: [[1,3]]
 *
 * Example 3:
 *
 * Input: arr = [3,8,-10,23,19,-4,-14,27]
 * Output: [[-14,-10],[19,23],[23,27]]
 *
 * Constraints:
 *
 * - 2 <= arr.length <= 10^5
 *
 * - -10^6 <= arr[i] <= 10^6
 */
public class Solution1200_MinimumAbsoluteDifference_Approach2 {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> result = new ArrayList<>();
        int minDiff = Integer.MAX_VALUE;
        
        for (int i = 0; i < arr.length - 1; i++) {
            int currentDiff = arr[i + 1] - arr[i];
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                result.clear();
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            } else if (currentDiff == minDiff) {
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }
        return result;
    }
}
