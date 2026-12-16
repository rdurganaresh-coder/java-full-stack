package leetcode.math_bits.lc_3468_find_the_number_of_copy_arrays.java;

// Problem: Find the Number of Copy Arrays
// Approach 1/3: [Python, Java, C++] Elegant & Short | O(n) | Greedy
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
public class Solution3468_FindTheNumberOfCopyArrays_Approach1 {
    public int countArrays(int[] original, int[][] bounds) {
        int left = bounds[0][0];
        int right = bounds[0][1];

        for (int i = 1; i < original.length; i++) {
            int diff = original[i] - original[i - 1];

            left = Math.max(left + diff, bounds[i][0]);
            right = Math.min(right + diff, bounds[i][1]);

            if (left > right) {
                return 0;
            }
        }

        return right - left + 1;
    }
}
