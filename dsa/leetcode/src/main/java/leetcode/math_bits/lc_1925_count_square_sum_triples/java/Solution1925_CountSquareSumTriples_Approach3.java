package leetcode.math_bits.lc_1925_count_square_sum_triples.java;

// Problem: Count Square Sum Triples
// Approach 3/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/count-square-sum-triples/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1925 - Count Square Sum Triples (Easy)
 *
 * A square triple (a,b,c) is a triple where a, b, and c are integers and a^2 + b^2 = c^2.
 *
 * Given an integer n, return the number of square triples such that 1 <= a, b, c <= n.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 2
 * Explanation: The square triples are (3,4,5) and (4,3,5).
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: 4
 * Explanation: The square triples are (3,4,5), (4,3,5), (6,8,10), and (8,6,10).
 *
 * Constraints:
 *
 * - 1 <= n <= 250
 */
public class Solution1925_CountSquareSumTriples_Approach3 {
    public int countTriples(int n) {
        int count = 0;  // → Initialize counter to zero. This will hold our final answer.
}
