package leetcode.binary_search.lc_1346_check_if_n_and_its_double_exist.java;

// Problem: Check If N and Its Double Exist
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/check-if-n-and-its-double-exist/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1346 - Check If N and Its Double Exist (Easy)
 *
 * Given an array arr of integers, check if there exist two indices i and j such that :
 *
 * - i != j
 *
 * - 0 <= i, j < arr.length
 *
 * - arr[i] == 2 * arr[j]
 *
 * Example 1:
 *
 * Input: arr = [10,2,5,3]
 * Output: true
 * Explanation: For i = 0 and j = 2, arr[i] == 10 == 2 * 5 == 2 * arr[j]
 *
 * Example 2:
 *
 * Input: arr = [3,1,7,11]
 * Output: false
 * Explanation: There is no i and j that satisfy the conditions.
 *
 * Constraints:
 *
 * - 2 <= arr.length <= 500
 *
 * - -10^3 <= arr[i] <= 10^3
 */
public class Solution1346_CheckIfNAndItsDoubleExist_Approach3 {

    public boolean checkIfExist(int[] arr) {
        // Step 1: Sort the array
        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            // Step 2: Calculate the target (double of current number)
            int target = 2 * arr[i];
            // Step 3: Custom binary search for the target
            int index = customBinarySearch(arr, target);
            // If the target exists and is not the same index
            if (index >= 0 && index != i) {
                return true;
            }
        }
        // No valid pair found
        return false;
    }

    //Implementation of binary search
    private int customBinarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            // Avoid potential overflow
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1; // Target not found
    }
}
