package leetcode.math_bits.lc_3468_find_the_number_of_copy_arrays.java;

// Problem: Find the Number of Copy Arrays
// Approach 3/3: Easy to understand - O(N) TC O(1) SC - Python/Java/C++
// Source: https://leetcode.com/problems/find-the-number-of-copy-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3468 - Find the Number of Copy Arrays (Medium)
 *
 * You are given an array original of length n and a 2D array bounds of length n x 2, where bounds[i] =
 * [u_i, v_i].
 *
 * You need to find the number of possible arrays copy of length n such that:
 *
 * - (copy[i] - copy[i - 1]) == (original[i] - original[i - 1]) for 1 <= i <= n - 1.
 *
 * - u_i <= copy[i] <= v_i for 0 <= i <= n - 1.
 *
 * Return the number of such arrays.
 *
 * Example 1:
 *
 * Input: original = [1,2,3,4], bounds = [[1,2],[2,3],[3,4],[4,5]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The possible arrays are:
 *
 * - [1, 2, 3, 4]
 *
 * - [2, 3, 4, 5]
 *
 * Example 2:
 *
 * Input: original = [1,2,3,4], bounds = [[1,10],[2,9],[3,8],[4,7]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The possible arrays are:
 *
 * - [1, 2, 3, 4]
 *
 * - [2, 3, 4, 5]
 *
 * - [3, 4, 5, 6]
 *
 * - [4, 5, 6, 7]
 *
 * Example 3:
 *
 * Input: original = [1,2,1,2], bounds = [[1,1],[2,3],[3,3],[2,3]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No array is possible.
 *
 * Constraints:
 *
 * - 2 <= n == original.length <= 10^5
 *
 * - 1 <= original[i] <= 10^9
 *
 * - bounds.length == n
 *
 * - bounds[i].length == 2
 *
 * - 1 <= bounds[i][0] <= bounds[i][1] <= 10^9
 */
public class Solution3468_FindTheNumberOfCopyArrays_Approach3 {
    public int countArrays(int[] original, int[][] bounds) {
        int n = original.length;
        int l = bounds[0][0];
        int r = bounds[0][1];

        for (int i = 1; i < n; i++) {
            int delta = original[i] - original[0];
            int lower = bounds[i][0] - delta;
            int upper = bounds[i][1] - delta;

            l = Math.max(l, lower);
            r = Math.min(r, upper);
        }

        return Math.max(0, r - l + 1);
    }
}
