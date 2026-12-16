package leetcode.arrays.lc_1053_previous_permutation_with_one_swap.java;

// Problem: Previous Permutation With One Swap
// Approach 2/3: One Pass Monotonic Stack O(n)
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
public class Solution1053_PreviousPermutationWithOneSwap_Approach2 {
    static int[] stack = new int[(int) 1e4];
    static int r;

    public int[] prevPermOpt1(int[] arr) {
        int n = arr.length;
        int index = -1;
        r = 0;
        for (int i = n-1; i >= 0; i--) {
            while (r > 0 && arr[stack[r-1]] <= arr[i]){
                if(arr[stack[r-1]] == arr[i]){
                    r--;
                    continue;
                }
                index = stack[--r];
            }
            if(index != -1){
                int t = arr[i];
                arr[i] = arr[index];
                arr[index] = t;
                return arr;
            }
            stack[r++] = i;
        }
        return arr;
    }
}
