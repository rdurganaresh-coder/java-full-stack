package leetcode.math_bits.lc_2413_smallest_even_multiple.java;

// Problem: Smallest Even Multiple
// Approach 1/2: Simple Modulo Check | O(1) | Java
// Source: https://leetcode.com/problems/smallest-even-multiple/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2413 - Smallest Even Multiple (Easy)
 *
 * Given a positive integer n, return the smallest positive integer that is a multiple of both 2 and n.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 10
 * Explanation: The smallest multiple of both 5 and 2 is 10.
 *
 * Example 2:
 *
 * Input: n = 6
 * Output: 6
 * Explanation: The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.
 *
 * Constraints:
 *
 * - 1 <= n <= 150
 */
public class Solution2413_SmallestEvenMultiple_Approach1 {
    public int smallestEvenMultiple(int n) {
        return n%2==0 ? n : n*2;
    }
}
