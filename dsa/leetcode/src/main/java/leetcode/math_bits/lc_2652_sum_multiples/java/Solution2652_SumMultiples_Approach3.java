package leetcode.math_bits.lc_2652_sum_multiples.java;

// Problem: Sum Multiples
// Approach 3/3: Beats 100%. O(1) in time and space complexity. | JAVA Mathematical solution. 
// Source: https://leetcode.com/problems/sum-multiples/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2652 - Sum Multiples (Easy)
 *
 * Given a positive integer n, find the sum of all integers in the range [1, n] inclusive that are divisible
 * by 3, 5, or 7.
 *
 * Return an integer denoting the sum of all numbers in the given range satisfying the constraint.
 *
 * Example 1:
 *
 * Input: n = 7
 * Output: 21
 * Explanation: Numbers in the range [1, 7] that are divisible by 3, 5, or 7 are 3, 5, 6, 7. The sum of
 * these numbers is 21.
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: 40
 * Explanation: Numbers in the range [1, 10] that are divisible by 3, 5, or 7 are 3, 5, 6, 7, 9, 10. The sum
 * of these numbers is 40.
 *
 * Example 3:
 *
 * Input: n = 9
 * Output: 30
 * Explanation: Numbers in the range [1, 9] that are divisible by 3, 5, or 7 are 3, 5, 6, 7, 9. The sum of
 * these numbers is 30.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^3
 */
public class Solution2652_SumMultiples_Approach3 {
    public int sumOfMultiples(int n) {
        int sum = 0;
        sum += 3 * ((n/3) * ((n/3) + 1))/2;
        sum += 5 * ((n/5) * ((n/5) + 1))/2;
        sum += 7 * ((n/7) * ((n/7) + 1))/2;
        sum -= 15 * ((n/15) * ((n/15) + 1))/2;
        sum -= 21 * ((n/21) * ((n/21) + 1))/2;
        sum -= 35 * ((n/35) * ((n/35) + 1))/2;
        sum += 105 * ((n/105) * ((n/105) + 1))/2;
        return sum;
    }
}
