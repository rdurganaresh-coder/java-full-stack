package leetcode.arrays.lc_1053_previous_permutation_with_one_swap.java;

// Problem: Previous Permutation With One Swap
// Approach 3/3: Previous Permutation Logic
// Source: https://leetcode.com/problems/previous-permutation-with-one-swap/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1053 - Previous Permutation With One Swap (Medium)
 *
 * Given an array of positive integers arr (not necessarily distinct), return the lexicographically largest
 * permutation that is smaller than arr, that can be made with exactly one swap. If it cannot be done, then
 * return the same array.
 *
 * Note that a swap exchanges the positions of two numbers arr[i] and arr[j]
 *
 * Example 1:
 *
 * Input: arr = [3,2,1]
 * Output: [3,1,2]
 * Explanation: Swapping 2 and 1.
 *
 * Example 2:
 *
 * Input: arr = [1,1,5]
 * Output: [1,1,5]
 * Explanation: This is already the smallest permutation.
 *
 * Example 3:
 *
 * Input: arr = [1,9,4,6,7]
 * Output: [1,7,4,6,9]
 * Explanation: Swapping 9 and 7.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^4
 *
 * - 1 <= arr[i] <= 10^4
 */
public class Solution1053_PreviousPermutationWithOneSwap_Approach3 {
    public int[] prevPermOpt1(int[] arr) {
        int l = arr.length, index = -1,min=Integer.MAX_VALUE,n=-1;
        for (int i = l - 1; i > 0; i--) {
            if (arr[i] < arr[i - 1]) {
                index = i - 1;
                break;
            }
        }
        if (index == -1)
            return arr;
        else {
            for (int i = index+1; i < l; i++) {
                if (arr[i] < arr[index] && min>arr[index]-arr[i]) {
                    min=arr[index]-arr[i];
                    n=i;
                }
            }
            int temp=arr[n];
            arr[n]=arr[index];
            arr[index]=temp;
        }
        return arr;
    }
}
