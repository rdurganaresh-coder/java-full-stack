package leetcode.binary_search.lc_0367_valid_perfect_square.java;

// Problem: Valid Perfect Square
// Approach 2/3: ✅ Fastest Solution | Unique Mathematical Solution | 0 ms runtime | Beat 100% 🚀🌟
// Source: https://leetcode.com/problems/valid-perfect-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #367 - Valid Perfect Square (Easy)
 *
 * Given a positive integer num, return true if num is a perfect square or false otherwise.
 *
 * A perfect square is an integer that is the square of an integer. In other words, it is the product of
 * some integer with itself.
 *
 * You must not use any built-in library function, such as sqrt.
 *
 * Example 1:
 *
 * Input: num = 16
 * Output: true
 * Explanation: We return true because 4 * 4 = 16 and 4 is an integer.
 *
 * Example 2:
 *
 * Input: num = 14
 * Output: false
 * Explanation: We return false because 3.742 * 3.742 = 14 and 3.742 is not an integer.
 *
 * Constraints:
 *
 * - 1 <= num <= 2^31 - 1
 */
public class Solution0367_ValidPerfectSquare_Approach2 {
    public boolean isPerfectSquare(long long num) {
        long x = num;
        while (x * x > num) {
            x = (x + num / x) / 2;
        }
        return x * x == num;
        
    }
}
