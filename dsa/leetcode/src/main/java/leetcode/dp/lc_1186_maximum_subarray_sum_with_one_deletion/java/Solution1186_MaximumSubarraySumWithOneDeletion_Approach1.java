package leetcode.dp.lc_1186_maximum_subarray_sum_with_one_deletion.java;

// Problem: Maximum Subarray Sum with One Deletion
// Approach 1/2: 🚀 Kadane's Algorithm | Easy Explanation | Java | Python | JS | C++| O(N) Time & O(1) Space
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
public class Solution1186_MaximumSubarraySumWithOneDeletion_Approach1 {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        if (n == 1) {
            return arr[0];
        }
        // maxNoDelete: Maximum subarray sum ending at index i with ZERO elements deleted.
        // This is the standard Kadane's algorithm state.
        int maxNoDelete = arr[0]; 

        // maxOneDelete: Maximum subarray sum ending at index i with EXACTLY ONE element deleted.
        // Initialized to arr[0] because at index 1, one option is to delete arr[1] 
        // and keep only arr[0].
        int maxOneDelete = arr[0];
        int result = arr[0];

        for (int i = 1; i < n; i++) {
            // We store the 'no-delete' result from the previous index (i-1).
            int prevNoDelete = maxNoDelete;
            /* Standard Kadane's logic: 
               Either extend the previous subarray or start a new one at the current index.
            */
            maxNoDelete = Math.max(maxNoDelete + arr[i], arr[i]);

            /* Two options for a subarray with one deletion:
               Option 1: (maxOneDelete + arr[i]) 
                         We already used our deletion on an earlier element. 
                         Therefore, we MUST include the current element arr[i].
               
               Option 2: (prevNoDelete) 
                         We choose to delete the current element arr[i] right now. 
                         The sum becomes the max sum ending at the previous index (i-1) 
                         where no elements were deleted.
            */
            maxOneDelete = Math.max(maxOneDelete + arr[i], prevNoDelete);
            // The answer is the best sum found across all indices, 
            // whether we deleted an element or not.
            result = Math.max(result, Math.max(maxNoDelete, maxOneDelete));
        }       
        return result;
    }
}
