package leetcode.two_pointers.lc_1089_duplicate_zeros.java;

// Problem: Duplicate Zeros
// Approach 2/2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
// Source: https://leetcode.com/problems/duplicate-zeros/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1089 - Duplicate Zeros (Easy)
 *
 * Given a fixed-length integer array arr, duplicate each occurrence of zero, shifting the remaining
 * elements to the right.
 *
 * Note that elements beyond the length of the original array are not written. Do the above modifications to
 * the input array in place and do not return anything.
 *
 * Example 1:
 *
 * Input: arr = [1,0,2,3,0,4,5,0]
 * Output: [1,0,0,2,3,0,0,4]
 * Explanation: After calling your function, the input array is modified to: [1,0,0,2,3,0,0,4]
 *
 * Example 2:
 *
 * Input: arr = [1,2,3]
 * Output: [1,2,3]
 * Explanation: After calling your function, the input array is modified to: [1,2,3]
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^4
 *
 * - 0 <= arr[i] <= 9
 */
public class Solution1089_DuplicateZeros_Approach2 {
    public void duplicateZeros(int[] arr) {
        int[] ans = new int[arr.length];
        int k = 0;

        for (int i = 0; i < arr.length; i++) {
            if (k == arr.length) {
                break;
            }

            if (arr[i] == 0) {
                ans[k++] = 0;

                if (k == arr.length) {
                    break;
                }

                ans[k++] = 0;
            } else {
                ans[k++] = arr[i];
            }
        }

        System.arraycopy(ans, 0, arr, 0, arr.length);
    }
}
