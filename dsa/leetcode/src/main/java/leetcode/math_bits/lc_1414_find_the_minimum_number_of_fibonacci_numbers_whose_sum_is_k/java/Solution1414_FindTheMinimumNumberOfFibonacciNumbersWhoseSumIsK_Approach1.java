package leetcode.math_bits.lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k.java;

// Problem: Find the Minimum Number of Fibonacci Numbers Whose Sum Is K
// Approach 1/2: EASIEST SOLUTION FOR BEGINNERS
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
public class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_Approach1 {
    public int findMinFibonacciNumbers(int k) {
        if(k == 1) return 1;
        int f1 = 1, f2 = 1;
        List<Integer> list = new ArrayList<>();
        list.add(1);
        while(f2 < k) {
            int nx = f1 + f2;
            f1 = f2;
            f2 = nx;
            list.add(nx);
        }
        int res = 0;
        for(int i = list.size() - 1; i >= 0 && k > 0; i--) {
            if(list.get(i) <= k) { // we dont need while loop because when we can subtract F fibonacci number from k (k = k - F) then k is always small then the current F 
                k -= list.get(i);
                res++;
            }
        }
        return res;
    }
}
