package leetcode.dp.lc_0397_integer_replacement.java;

// Problem: Integer Replacement
// Approach 1/3: ✅🔥🔥 Explained! No BFS, No DP, Optimal Greedy Proved By Bit Manipulation!🔥🔥✅
// Source: https://leetcode.com/problems/integer-replacement/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #397 - Integer Replacement (Medium)
 *
 * Given a positive integer n, you can apply one of the following operations:
 *
 * - If n is even, replace n with n / 2.
 *
 * - If n is odd, replace n with either n + 1 or n - 1.
 *
 * Return the minimum number of operations needed for n to become 1.
 *
 * Example 1:
 *
 * Input: n = 8
 * Output: 3
 * Explanation: 8 -> 4 -> 2 -> 1
 *
 * Example 2:
 *
 * Input: n = 7
 * Output: 4
 * Explanation: 7 -> 8 -> 4 -> 2 -> 1
 * or 7 -> 6 -> 3 -> 2 -> 1
 *
 * Example 3:
 *
 * Input: n = 4
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0397_IntegerReplacement_Approach1 {
    // please upvote :)
    public int integerReplacement(int n) {
        long num = n;  // use long to avoid overflow on n+1
        int cnt = 0;
        while (num != 1) {
            if (num % 2 == 0) {
                num /= 2;
            } else {
                if (num == 3 || num % 4 == 1) {
                    num--;
                } else {
                    num++;
                }
            }
            cnt++;
        }
        return cnt;
    }
}
