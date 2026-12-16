package leetcode.dp.lc_0646_maximum_length_of_pair_chain.java;

// Problem: Maximum Length of Pair Chain
// Approach 1/1: Video Solution
// Source: https://leetcode.com/problems/maximum-length-of-pair-chain/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #646 - Maximum Length of Pair Chain (Medium)
 *
 * You are given an array of n pairs pairs where pairs[i] = [left_i, right_i] and left_i < right_i.
 *
 * A pair p2 = [c, d] follows a pair p1 = [a, b] if b < c. A chain of pairs can be formed in this fashion.
 *
 * Return the length longest chain which can be formed.
 *
 * You do not need to use up all the given intervals. You can select pairs in any order.
 *
 * Example 1:
 *
 * Input: pairs = [[1,2],[2,3],[3,4]]
 * Output: 2
 * Explanation: The longest chain is [1,2] -> [3,4].
 *
 * Example 2:
 *
 * Input: pairs = [[1,2],[7,8],[4,5]]
 * Output: 3
 * Explanation: The longest chain is [1,2] -> [4,5] -> [7,8].
 *
 * Constraints:
 *
 * - n == pairs.length
 *
 * - 1 <= n <= 1000
 *
 * - -1000 <= left_i < right_i <= 1000
 */
public class Solution0646_MaximumLengthOfPairChain {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[1]));

        int[] prev = pairs[0];
        int res = 1;

        for (int i = 1; i < pairs.length; i++) {
            int[] cur = pairs[i];
            if (cur[0] > prev[1]) {
                res++;
                prev = cur;
            }
        }

        return res;        
    }
}
