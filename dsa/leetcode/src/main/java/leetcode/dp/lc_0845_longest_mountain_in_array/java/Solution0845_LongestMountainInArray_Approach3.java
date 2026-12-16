package leetcode.dp.lc_0845_longest_mountain_in_array.java;

// Problem: Longest Mountain in Array
// Approach 3/3: Easy to Understand (with Diagram) | Optimal Java Solution | Time Complexity: O(n)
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
public class Solution0845_LongestMountainInArray_Approach3 {
    public int longestMountain(int[] arr) {
         // A mountain needs at least 3 elements
        if(arr.length < 3)
            return 0;
        int ans = 0;
        int si =0; // si -> start index of a potential mountain
        int i = si+1; //i -> moving pointer to scan the array
        while(i<arr.length){
            // If the slope is flat or decreasing, a mountain cannot start here.
            // Move the start index forward and continue scanning.
            if(arr[i] <= arr[i-1]){
                si=i;
                i++;
                continue;
            }
            // Climb up: strictly increasing sequence until we reach the peak
            while(i<arr.length && arr[i] > arr[i-1]){
                i++;
            }
            // If we reached the end or encountered a flat slope,
            // then this cannot form a valid mountain
            // Reset start
            if(i==arr.length || arr[i] == arr[i-1])
                continue;        
            
            // Descend: strictly decreasing sequence after the peak
            while(i<arr.length && arr[i] < arr[i-1])
                i++;
            
            // i is already one step past the last valid element of the mountain,
            // so the mountain length is (i - si)
            ans = Math.max(i-si, ans);

            // Reset start index to the last element of the mountain
            // This allows detection of overlapping mountains
            si=i-1;
        }

        return ans;
    }
}
