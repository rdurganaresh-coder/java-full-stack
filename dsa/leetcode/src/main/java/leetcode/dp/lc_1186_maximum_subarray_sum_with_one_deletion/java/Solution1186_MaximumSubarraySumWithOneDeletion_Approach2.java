package leetcode.dp.lc_1186_maximum_subarray_sum_with_one_deletion.java;

// Problem: Maximum Subarray Sum with One Deletion
// Approach 2/2: Java | With Explanation | Kadan's
// Source: https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1186 - Maximum Subarray Sum with One Deletion (Medium)
 *
 * Given an array of integers, return the maximum sum for a non-empty subarray (contiguous elements) with at
 * most one element deletion. In other words, you want to choose a subarray and optionally delete one
 * element from it so that there is still at least one element left and the sum of the remaining elements is
 * maximum possible.
 *
 * Note that the subarray needs to be non-empty after deleting one element.
 *
 * Example 1:
 *
 * Input: arr = [1,-2,0,3]
 * Output: 4
 * Explanation: Because we can choose [1, -2, 0, 3] and drop -2, thus the subarray [1, 0, 3] becomes the
 * maximum value.
 *
 * Example 2:
 *
 * Input: arr = [1,-2,-2,3]
 * Output: 3
 * Explanation: We just choose [3] and it's the maximum sum.
 *
 * Example 3:
 *
 * Input: arr = [-1,-1,-1,-1]
 * Output: -1
 * Explanation: The final subarray needs to be non-empty. You can't choose [-1] and delete -1 from it, then
 * get an empty subarray to make the sum equals to 0.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - -10^4 <= arr[i] <= 10^4
 */
public class Solution1186_MaximumSubarraySumWithOneDeletion_Approach2 {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        
        // Handle edge case for empty array (though problem states non-empty subarray)
        if (n == 0) {
            return 0; // Or handle as per problem's specific constraints for empty array
        }
        
        // max_ending_here_no_del: Max sum of subarray ending at current index, with no deletions.
        // This is the standard Kadane's.
        int max_ending_here_no_del = arr[0];
        
        // max_ending_here_with_del: Max sum of subarray ending at current index, with exactly one deletion.
        // For the first element, if we consider a deletion, it leaves an empty array,
        // which is not allowed. So, it's effectively max sum ending at arr[0] without deletion,
        // or a very small number if we assume deletion leads to non-empty result only for longer subarrays.
        // Initializing with arr[0] means "no deletion considered yet, current subarray sum is arr[0]".
        int max_ending_here_with_del = arr[0]; 
        
        // overall_max_sum: The global maximum sum found so far, considering both states.
        // Initialize with arr[0] as a single element is a valid non-empty subarray.
        int overall_max_sum = arr[0];

        for (int i = 1; i < n; i++) {
            // To calculate max_ending_here_with_del for current index i:
            // Option 1: Delete arr[i]. The sum comes from max_ending_here_no_del from the previous index (i-1).
            // Option 2: Don't delete arr[i]. The deletion happened somewhere before i, so extend the previous
            // max_ending_here_with_del by adding arr[i].
            max_ending_here_with_del = Math.max(max_ending_here_no_del, max_ending_here_with_del + arr[i]);

            // Calculate max_ending_here_no_del for current index i (standard Kadane's logic):
            // Option 1: Start a new subarray with arr[i] (if arr[i] is greater than extending the previous).
            // Option 2: Extend the previous max_ending_here_no_del by adding arr[i].
            max_ending_here_no_del = Math.max(arr[i], max_ending_here_no_del + arr[i]);
            
            // Update the overall maximum sum. It could be either a subarray without deletion
            // or a subarray with one deletion.
            overall_max_sum = Math.max(overall_max_sum, max_ending_here_no_del);
            overall_max_sum = Math.max(overall_max_sum, max_ending_here_with_del);
        }

        return overall_max_sum;
    }
}
