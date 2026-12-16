package leetcode.binary_search.lc_1346_check_if_n_and_its_double_exist.java;

// Problem: Check If N and Its Double Exist
// Approach 1/3: Official Editorial #1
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
public class Solution1346_CheckIfNAndItsDoubleExist_Approach1 {

    public boolean checkIfExist(int[] arr) {
        // Step 1: Iterate through all pairs of indices
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                // Step 2: Check the conditions
                if (i != j && arr[i] == 2 * arr[j]) {
                    return true;
                }
            }
        }
        // No valid pair found
        return false;
    }
}
