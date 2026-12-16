package leetcode.binary_search.lc_0367_valid_perfect_square.java;

// Problem: Valid Perfect Square
// Approach 1/3: Valid Perfect Square | [Java] Most Optimal Solution | Beats 100% ✅✅ | Binary Serach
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
public class Solution0367_ValidPerfectSquare_Approach1 {
    public boolean isPerfectSquare(int num) {
        //Pointers for Binary Search
        int left = 1, right = num;
        //Binary Search
        while (left <= right) {
            int mid = (left + right)/2;
            // Necessary to prevent innacurate results for large numbers
            long midSquare = (long) mid * mid;
            //We found our perfect square, return true
            if (midSquare == num) return true;
            //We did not find our target, adjust the pointers
            else if (midSquare > num) right = mid - 1;
            else {
                left = mid + 1;
            }
        }
        //We went through the whole loop and never found a perfect square, so there is none
        return false;
    }
}
