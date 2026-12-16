package leetcode.binary_search.lc_0793_preimage_size_of_factorial_zeroes_function.java;

// Problem: Preimage Size of Factorial Zeroes Function
// Approach 2/2: Java[Searching - 6] : Interview Prep[Bootcamp]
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
public class Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2 {
    public int preimageSizeFZF(int k) {
        long left = first(k);
        long right = first((long) k + 1);
        return (int) (right - left);
    }

    private long first(long k) {
        long left = 0, right = 5 * (k + 1);

        while (left < right) {

            long mid = left + (right - left) / 2;

            if (count(mid) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private long count(long n) {
        long zeros = 0;

        while (n > 0) {
            n /= 5;
            zeros += n;
        }

        return zeros;
    }
}
