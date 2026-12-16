package leetcode.dp.lc_1035_uncrossed_lines.java;

// Problem: Uncrossed Lines
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/uncrossed-lines/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1035 - Uncrossed Lines (Medium)
 *
 * You are given two integer arrays nums1 and nums2. We write the integers of nums1 and nums2 (in the order
 * they are given) on two separate horizontal lines.
 *
 * We may draw connecting lines: a straight line connecting two numbers nums1[i] and nums2[j] such that:
 *
 * - nums1[i] == nums2[j], and
 *
 * - the line we draw does not intersect any other connecting (non-horizontal) line.
 *
 * Note that a connecting line cannot intersect even at the endpoints (i.e., each number can only belong to
 * one connecting line).
 *
 * Return the maximum number of connecting lines we can draw in this way.
 *
 * Example 1:
 *
 * Input: nums1 = [1,4,2], nums2 = [1,2,4]
 * Output: 2
 * Explanation: We can draw 2 uncrossed lines as in the diagram.
 * We cannot draw 3 uncrossed lines, because the line from nums1[1] = 4 to nums2[2] = 4 will intersect the
 * line from nums1[2]=2 to nums2[1]=2.
 *
 * Example 2:
 *
 * Input: nums1 = [2,5,1,2,5], nums2 = [10,5,2,1,5,2]
 * Output: 3
 *
 * Example 3:
 *
 * Input: nums1 = [1,3,7,1,7,5], nums2 = [1,9,2,5,1]
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 500
 *
 * - 1 <= nums1[i], nums2[j] <= 2000
 */
public class Solution1035_UncrossedLines_Approach1 {
    private int solve(int i, int j, int[] nums1, int[] nums2, int[][] memo) {
        if (i <= 0 || j <= 0) {
            return 0;
        }

        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        if (nums1[i - 1] == nums2[j - 1]) {
            memo[i][j] = 1 + solve(i - 1, j - 1, nums1, nums2, memo);
        } else {
            memo[i][j] =
                Math.max(solve(i, j - 1, nums1, nums2, memo), solve(i - 1, j, nums1, nums2, memo));
        }
        return memo[i][j];
    }

    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[][] memo = new int[n1 + 1][n2 + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(n1, n2, nums1, nums2, memo);
    }
}
