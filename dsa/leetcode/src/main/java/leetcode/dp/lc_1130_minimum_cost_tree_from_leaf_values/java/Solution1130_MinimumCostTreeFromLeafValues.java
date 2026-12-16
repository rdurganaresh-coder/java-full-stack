package leetcode.dp.lc_1130_minimum_cost_tree_from_leaf_values.java;

// Problem: Minimum Cost Tree From Leaf Values
// Approach 1/1: 🌟 Super Easy Explanation 😄 | Beats 100% | Best Solution | 🚀 Recursion → 💡 DP → ⚡ Monotonic Stack
// Source: https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1130 - Minimum Cost Tree From Leaf Values (Medium)
 *
 * Given an array arr of positive integers, consider all binary trees such that:
 *
 * - Each node has either 0 or 2 children;
 *
 * - The values of arr correspond to the values of each leaf in an in-order traversal of the tree.
 *
 * - The value of each non-leaf node is equal to the product of the largest leaf value in its left and right
 * subtree, respectively.
 *
 * Among all possible binary trees considered, return the smallest possible sum of the values of each non-
 * leaf node. It is guaranteed this sum fits into a 32-bit integer.
 *
 * A node is a leaf if and only if it has zero children.
 *
 * Example 1:
 *
 * Input: arr = [6,2,4]
 * Output: 32
 * Explanation: There are two possible trees shown.
 * The first has a non-leaf node sum 36, and the second has non-leaf node sum 32.
 *
 * Example 2:
 *
 * Input: arr = [4,11]
 * Output: 44
 *
 * Constraints:
 *
 * - 2 <= arr.length <= 40
 *
 * - 1 <= arr[i] <= 15
 *
 * - It is guaranteed that the answer fits into a 32-bit signed integer (i.e., it is less than 2^31).
 */
public class Solution1130_MinimumCostTreeFromLeafValues {
    int findMax(int l, int h, int[] arr) {
        int maxi = 0;
        for (int i = l; i <= h; i++)
            maxi = Math.max(maxi, arr[i]);
        return maxi;
    }

    int fun(int l, int h, int[] arr) {
        if (l == h) return 0;
        if (l == h - 1) return arr[l] * arr[h];
        int ans = Integer.MAX_VALUE;
        for (int i = l; i < h; i++) {
            int max1 = findMax(l, i, arr);
            int max2 = findMax(i + 1, h, arr);
            int temp = fun(l, i, arr) + fun(i + 1, h, arr);
            ans = Math.min(ans, (max1 * max2) + temp);
        }
        return ans;
    }

    public int mctFromLeafValues(int[] arr) {
        return fun(0, arr.length - 1, arr);
    }
}
