package leetcode.two_pointers.lc_0202_happy_number.java;

// Problem: Happy Number
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/happy-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #202 - Happy Number (Easy)
 *
 * Write an algorithm to determine if a number n is happy.
 *
 * A happy number is a number defined by the following process:
 *
 * - Starting with any positive integer, replace the number by the sum of the squares of its digits.
 *
 * - Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle
 * which does not include 1.
 *
 * - Those numbers for which this process ends in 1 are happy.
 *
 * Return true if n is a happy number, and false if not.
 *
 * Example 1:
 *
 * Input: n = 19
 * Output: true
 * Explanation:
 * 1^2 + 9^2 = 82
 * 8^2 + 2^2 = 68
 * 6^2 + 8^2 = 100
 * 1^2 + 0^2 + 0^2 = 1
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0202_HappyNumber_Approach3 {

    public boolean isHappy(int n) {
        if (n == 1 || n == -1) {
            return true;
        }

        Set<Integer> visit = new HashSet<Integer>();

        // compute square until getting duplicate value
        while (!visit.contains(n)) {
            visit.add(n);
            // using helper function to compute the sum of squares
            n = sumOfSquare(n);

            if (n == 1) return true;
        }

        return false;
    }

    public int sumOfSquare(int n) {
        int output = 0;

        while (n != 0) {
            int digit = n % 10;
            digit = digit * digit;
            output += digit;
            n = n / 10;
        }

        return output;
    }
}
