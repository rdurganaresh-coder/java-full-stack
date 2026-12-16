package leetcode.dp.lc_0845_longest_mountain_in_array.java;

// Problem: Longest Mountain in Array
// Approach 2/3: Beats 100% | Peak Finding & Two Pointers | Java | C++ | Python
// Source: https://leetcode.com/problems/longest-mountain-in-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #845 - Longest Mountain in Array (Medium)
 *
 * You may recall that an array arr is a mountain array if and only if:
 *
 * - arr.length >= 3
 *
 * - There exists some index i (0-indexed) with 0 < i < arr.length - 1 such that:
 *
 * - arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
 *
 * - arr[i] > arr[i + 1] > ... > arr[arr.length - 1]
 *
 * Given an integer array arr, return the length of the longest subarray, which is a mountain. Return 0 if
 * there is no mountain subarray.
 *
 * Example 1:
 *
 * Input: arr = [2,1,4,7,3,2,5]
 * Output: 5
 * Explanation: The largest mountain is [1,4,7,3,2] which has length 5.
 *
 * Example 2:
 *
 * Input: arr = [2,2,2]
 * Output: 0
 * Explanation: There is no mountain.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^4
 *
 * - 0 <= arr[i] <= 10^4
 *
 * Follow up:
 *
 * - Can you solve it using only one pass?
 *
 * - Can you solve it in O(1) space?
 */
public class Solution0845_LongestMountainInArray_Approach2 {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        if (n < 3) {
            return 0;
        }
        int maxLen = 0;
        
        for (int i = 1; i < n - 1; i++) {
            // Identify a peak
            if (arr[i] > arr[i + 1] && arr[i] > arr[i - 1]) {
                int left = i - 1;
                int right = i + 1;
                
                // Expand down the left slope
                while (left > 0 && arr[left] > arr[left - 1]) {
                    left--;
                }
                // Expand down the right slope
                while (right < n - 1 && arr[right + 1] < arr[right]) {
                    right++;
                }

                maxLen = Math.max(maxLen, right - left + 1);
                
                // Fast-forward i to the end of the right slope
                i = right;
            }
        }
        return maxLen;
    }
}
