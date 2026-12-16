package leetcode.math_bits.lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k.java;

// Problem: Find the Minimum Number of Fibonacci Numbers Whose Sum Is K
// Approach 2/2: 1414. Find the Minimum Number of Fibonacci Numbers Whose Sum Is K
// Source: https://leetcode.com/problems/find-the-minimum-number-of-fibonacci-numbers-whose-sum-is-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1414 - Find the Minimum Number of Fibonacci Numbers Whose Sum Is K (Medium)
 *
 * Given an integer k, return the minimum number of Fibonacci numbers whose sum is equal to k. The same
 * Fibonacci number can be used multiple times.
 *
 * The Fibonacci numbers are defined as:
 *
 * - F_1 = 1
 *
 * - F_2 = 1
 *
 * - F_n = F_n-1 + F_n-2 for n > 2.
 *
 * It is guaranteed that for the given constraints we can always find such Fibonacci numbers that sum up to k.
 *
 * Example 1:
 *
 * Input: k = 7
 * Output: 2
 * Explanation: The Fibonacci numbers are: 1, 1, 2, 3, 5, 8, 13, ...
 * For k = 7 we can use 2 + 5 = 7.
 *
 * Example 2:
 *
 * Input: k = 10
 * Output: 2
 * Explanation: For k = 10 we can use 2 + 8 = 10.
 *
 * Example 3:
 *
 * Input: k = 19
 * Output: 3
 * Explanation: For k = 19 we can use 1 + 5 + 13 = 19.
 *
 * Constraints:
 *
 * - 1 <= k <= 10^9
 */
public class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach2 {
    public int findMinFibonacciNumbers(int k) {
        List<Integer> fibonacci = new ArrayList<>();
        fibonacci.add(1);
        fibonacci.add(1);
        int length = 2;

        for (; fibonacci.get(length - 1) <= k; length++) fibonacci.add(fibonacci.get(length - 1) + fibonacci.get(length - 2));

        int count = 0;
        while (k > 0) {
            int position = Collections.binarySearch(fibonacci, k);
            if (position < 0) // Number not found
                position = -position - 2; // Closest number that is less than k
            k -= fibonacci.get(position);
            count++;
        }
        return count;
    }
}
