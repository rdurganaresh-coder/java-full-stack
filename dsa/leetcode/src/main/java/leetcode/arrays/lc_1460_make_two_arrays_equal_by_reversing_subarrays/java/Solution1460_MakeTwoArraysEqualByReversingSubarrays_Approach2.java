package leetcode.arrays.lc_1460_make_two_arrays_equal_by_reversing_subarrays.java;

// Problem: Make Two Arrays Equal by Reversing Subarrays
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1460 - Make Two Arrays Equal by Reversing Subarrays (Easy)
 *
 * You are given two integer arrays of equal length target and arr. In one step, you can select any non-
 * empty subarray of arr and reverse it. You are allowed to make any number of steps.
 *
 * Return true if you can make arr equal to target or false otherwise.
 *
 * Example 1:
 *
 * Input: target = [1,2,3,4], arr = [2,4,1,3]
 * Output: true
 * Explanation: You can follow the next steps to convert arr to target:
 * 1- Reverse subarray [2,4,1], arr becomes [1,4,2,3]
 * 2- Reverse subarray [4,2], arr becomes [1,2,4,3]
 * 3- Reverse subarray [4,3], arr becomes [1,2,3,4]
 * There are multiple ways to convert arr to target, this is not the only way to do so.
 *
 * Example 2:
 *
 * Input: target = [7], arr = [7]
 * Output: true
 * Explanation: arr is equal to target without any reverses.
 *
 * Example 3:
 *
 * Input: target = [3,7,9], arr = [3,7,11]
 * Output: false
 * Explanation: arr does not have value 9 and it can never be converted to target.
 *
 * Constraints:
 *
 * - target.length == arr.length
 *
 * - 1 <= target.length <= 1000
 *
 * - 1 <= target[i] <= 1000
 *
 * - 1 <= arr[i] <= 1000
 */
public class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2 {

    public boolean canBeEqual(int[] target, int[] arr) {
        // Dictionary to maintain frequency count for arr
        Map<Integer, Integer> arrFreq = new HashMap<>();
        for (int num : arr) {
            arrFreq.put(num, arrFreq.getOrDefault(num, 0) + 1);
        }

        // Dictionary to maintain frequency count for target
        Map<Integer, Integer> targetFreq = new HashMap<>();
        for (int num : target) {
            targetFreq.put(num, targetFreq.getOrDefault(num, 0) + 1);
        }

        // Number of distinct elements of the 2 arrays are not equal
        if (arrFreq.keySet().size() != targetFreq.keySet().size()) {
            return false;
        }

        for (int num : arrFreq.keySet()) {
            // Frequency for num differs
            if (targetFreq.getOrDefault(num, 0) != arrFreq.get(num)) {
                return false;
            }
        }

        return true;
    }
}
