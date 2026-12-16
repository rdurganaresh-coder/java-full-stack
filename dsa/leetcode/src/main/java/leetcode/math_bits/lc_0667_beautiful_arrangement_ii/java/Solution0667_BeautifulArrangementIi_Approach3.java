package leetcode.math_bits.lc_0667_beautiful_arrangement_ii.java;

// Problem: Beautiful Arrangement II
// Approach 3/3: Fastest and simplest algorithm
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
public class Solution0667_BeautifulArrangementIi_Approach3 {
    public int[] constructArray(int n, int k) {
        int[] res = new int[n];
        int left = 1, right = n;

        // 1,2,3... 
        for ( int i=0; i < (n-k); i++ ) {
            res[i] = left++;
        }

        // maximum element at (n-k)th index
        res[n-k] = right--;

        boolean add_left = true;
        
        // for index b/w [n-k+1,n) -> alternate b/w min and max
        for ( int i=n-k+1; i < n; i++ ) {
            res[i] = (add_left) ? left++ : right--;
            add_left = !add_left;
        }

        return res;
    }
}
