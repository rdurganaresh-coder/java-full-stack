package leetcode.math_bits.lc_1304_find_n_unique_integers_sum_up_to_zero.java;

// Problem: Find N Unique Integers Sum up to Zero
// Approach 2/3: Elegant Closed form 1 liner Solutions
// Source: https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1304 - Find N Unique Integers Sum up to Zero (Easy)
 *
 * Given an integer n, return any array containing n unique integers such that they add up to 0.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: [-7,-1,1,3,4]
 * Explanation: These arrays also are accepted [-5,-1,1,2,3] , [-3,-1,2,-2,4].
 *
 * Example 2:
 *
 * Input: n = 3
 * Output: [-1,0,1]
 *
 * Example 3:
 *
 * Input: n = 1
 * Output: [0]
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution1304_FindNUniqueIntegersSumUpToZero_Approach2 {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        res[0] = n * (1 - n) / 2;
        for (int i = 1; i < n; ++i)
            res[i] = i;
        return res;
    }
}
