package leetcode.binary_search.lc_3350_adjacent_increasing_subarrays_detection_ii.java;

// Problem: Adjacent Increasing Subarrays Detection II
// Approach 3/3: From Brute force to Single Pass O(n) | C++ | Python | Java | JS ✅
// Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3350 - Adjacent Increasing Subarrays Detection II (Medium)
 *
 * Given an array nums of n integers, your task is to find the maximum value of k for which there exist two
 * adjacent subarrays of length k each, such that both subarrays are strictly increasing. Specifically,
 * check if there are two subarrays of length k starting at indices a and b (a < b), where:
 *
 * - Both subarrays nums[a..a + k - 1] and nums[b..b + k - 1] are strictly increasing.
 *
 * - The subarrays must be adjacent, meaning b = a + k.
 *
 * Return the maximum possible value of k.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [2,5,7,8,9,2,3,4,3,1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * - The subarray starting at index 2 is [7, 8, 9], which is strictly increasing.
 *
 * - The subarray starting at index 5 is [2, 3, 4], which is also strictly increasing.
 *
 * - These two subarrays are adjacent, and 3 is the maximum possible value of k for which two such adjacent
 * strictly increasing subarrays exist.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,4,4,4,5,6,7]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The subarray starting at index 0 is [1, 2], which is strictly increasing.
 *
 * - The subarray starting at index 2 is [3, 4], which is also strictly increasing.
 *
 * - These two subarrays are adjacent, and 2 is the maximum possible value of k for which two such adjacent
 * strictly increasing subarrays exist.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 2 * 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3 {
    public int maxIncreasingSubarrays(int[] nums) {
        int n = nums.length;
        int maxK = 0, prev = 0, curr = 1;        
        // walk through and track the length of increasing runs
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                // still climbing the hill
                curr++;
            } else {
                // hit a break! time to calculate what we can get
                // option 1: split the current run in half
                // option 2: use prev run + current run back-to-back
                maxK = Math.max(maxK, Math.max(curr / 2, Math.min(prev, curr)));
                
                // current run becomes the previous for next iteration
                prev = curr;
                curr = 1;  // reset for new run
            }
        }        
        // don't forget the last run (no break at the end to trigger calculation)
        maxK = Math.max(maxK, Math.max(curr / 2, Math.min(prev, curr)));        
        return maxK;
    }
}
