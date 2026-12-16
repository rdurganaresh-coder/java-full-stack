package leetcode.math_bits.lc_0371_sum_of_two_integers.java;

// Problem: Sum of Two Integers
// Approach 1/2: 🌀IN-DEPTH EXPLANATION🌃 | EASY-CLEAN SOLUTION✅| 💯BEATS 100⚡[PYTHON(masking)/C++/Java/JS]🍨
// Source: https://leetcode.com/problems/sum-of-two-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #371 - Sum of Two Integers (Medium)
 *
 * Given two integers a and b, return the sum of the two integers without using the operators + and -.
 *
 * Example 1:
 *
 * Input: a = 1, b = 2
 * Output: 3
 *
 * Example 2:
 *
 * Input: a = 2, b = 3
 * Output: 5
 *
 * Constraints:
 *
 * - -1000 <= a, b <= 1000
 */
public class Solution0371_SumOfTwoIntegers_Approach1 {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry; 
        }
        return a;
    }
}
