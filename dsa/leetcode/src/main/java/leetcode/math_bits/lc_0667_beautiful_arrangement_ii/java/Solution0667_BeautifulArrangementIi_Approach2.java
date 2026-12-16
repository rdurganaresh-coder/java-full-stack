package leetcode.math_bits.lc_0667_beautiful_arrangement_ii.java;

// Problem: Beautiful Arrangement II
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/beautiful-arrangement-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #667 - Beautiful Arrangement II (Medium)
 *
 * Given two integers n and k, construct a list answer that contains n different positive integers ranging
 * from 1 to n and obeys the following requirement:
 *
 * - Suppose this list is answer = [a_1, a_2, a_3, ... , a_n], then the list [|a_1 - a_2|, |a_2 - a_3|, |a_3
 * - a_4|, ... , |a_n-1 - a_n|] has exactly k distinct integers.
 *
 * Return the list answer. If there multiple valid answers, return any of them.
 *
 * Example 1:
 *
 * Input: n = 3, k = 1
 * Output: [1,2,3]
 * Explanation: The [1,2,3] has three different positive integers ranging from 1 to 3, and the [1,1] has
 * exactly 1 distinct integer: 1
 *
 * Example 2:
 *
 * Input: n = 3, k = 2
 * Output: [1,3,2]
 * Explanation: The [1,3,2] has three different positive integers ranging from 1 to 3, and the [2,1] has
 * exactly 2 distinct integers: 1 and 2.
 *
 * Constraints:
 *
 * - 1 <= k < n <= 10^4
 */
public class Solution0667_BeautifulArrangementIi_Approach2 {

    public int[] constructArray(int n, int k) {
        int[] ans = new int[n];
        int c = 0;
        for (int v = 1; v < n - k; v++) {
            ans[c++] = v;
        }
        for (int i = 0; i <= k; i++) {
            ans[c++] = (i % 2 == 0) ? (n - k + i / 2) : (n - i / 2);
        }
        return ans;
    }
}
