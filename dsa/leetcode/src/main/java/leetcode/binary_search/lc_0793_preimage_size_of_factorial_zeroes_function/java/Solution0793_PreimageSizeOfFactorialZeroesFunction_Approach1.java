package leetcode.binary_search.lc_0793_preimage_size_of_factorial_zeroes_function.java;

// Problem: Preimage Size of Factorial Zeroes Function
// Approach 1/2: Preimage Size of Factorial Zeroes Function | Numerical Methods
// Source: https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #793 - Preimage Size of Factorial Zeroes Function (Hard)
 *
 * Let f(x) be the number of zeroes at the end of x!. Recall that x! = 1 * 2 * 3 * ... * x and by
 * convention, 0! = 1.
 *
 * - For example, f(3) = 0 because 3! = 6 has no zeroes at the end, while f(11) = 2 because 11! = 39916800
 * has two zeroes at the end.
 *
 * Given an integer k, return the number of non-negative integers x have the property that f(x) = k.
 *
 * Example 1:
 *
 * Input: k = 0
 * Output: 5
 * Explanation: 0!, 1!, 2!, 3!, and 4! end with k = 0 zeroes.
 *
 * Example 2:
 *
 * Input: k = 5
 * Output: 0
 * Explanation: There is no x such that x! ends in k = 5 zeroes.
 *
 * Example 3:
 *
 * Input: k = 3
 * Output: 5
 *
 * Constraints:
 *
 * - 0 <= k <= 10^9
 */
public class Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1 {
    public int preimageSizeFZF(int k) {
        int start = k * 4;
        while (true) {
            int H = trailingZeroes(start);
            if (H == k) return 5;
            if (H > k) break;
            start++;
        }
        return 0;
    }

    private int trailingZeroes(int n) {
        int sum = 0;
        for (int i = 1; i <= 13; i++) {
            sum += n / (int) Math.pow(5, i);
        }
        return sum;
    }
}
