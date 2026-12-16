package leetcode.binary_search.lc_1346_check_if_n_and_its_double_exist.java;

// Problem: Check If N and Its Double Exist
// Approach 2/3: Official Editorial #2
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
public class Solution1346_CheckIfNAndItsDoubleExist_Approach2 {

    public boolean checkIfExist(int[] arr) {
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            // Check if 2 * num or num / 2 exists in the set
            if (
                seen.contains(2 * num) ||
                (num % 2 == 0 && seen.contains(num / 2))
            ) {
                return true;
            }
            // Add the current number to the set
            seen.add(num);
        }
        // No valid pair found
        return false;
    }
}
