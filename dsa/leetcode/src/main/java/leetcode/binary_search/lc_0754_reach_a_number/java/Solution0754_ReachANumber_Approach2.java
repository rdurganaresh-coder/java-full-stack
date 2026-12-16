package leetcode.binary_search.lc_0754_reach_a_number.java;

// Problem: Reach a Number
// Approach 2/2: Binary Search solution beats 100% easy to understand JAVA
// Source: https://leetcode.com/problems/reach-a-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #754 - Reach a Number (Medium)
 *
 * You are standing at position 0 on an infinite number line. There is a destination at position target.
 *
 * You can make some number of moves numMoves so that:
 *
 * - On each move, you can either go left or right.
 *
 * - During the i^th move (starting from i == 1 to i == numMoves), you take i steps in the chosen direction.
 *
 * Given the integer target, return the minimum number of moves required (i.e., the minimum numMoves) to
 * reach the destination.
 *
 * Example 1:
 *
 * Input: target = 2
 * Output: 3
 * Explanation:
 * On the 1^st move, we step from 0 to 1 (1 step).
 * On the 2^nd move, we step from 1 to -1 (2 steps).
 * On the 3^rd move, we step from -1 to 2 (3 steps).
 *
 * Example 2:
 *
 * Input: target = 3
 * Output: 2
 * Explanation:
 * On the 1^st move, we step from 0 to 1 (1 step).
 * On the 2^nd move, we step from 1 to 3 (2 steps).
 *
 * Constraints:
 *
 * - -10^9 <= target <= 10^9
 *
 * - target != 0
 */
public class Solution0754_ReachANumber_Approach2 {
    public int reachNumber(int target) {
//         // target = Math.abs(target); // We only care about the absolute value
//         // int sum = 0;
//         // int steps = 0;

//         // while (sum < target || (sum - target) % 2 != 0) {
//         //     steps++;
//         //     sum += steps;
//         // }

//         // return steps;

        // Optimised approach

        target = Math.abs(target);
        int start = 0, end = target; 
        while (start < end) {
            int mid = start + (end - start) / 2;
            long sum = ((long) mid * (mid + 1)) / 2; 
            if (sum < target) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        int n = end;
        long sum = ((long) n * (n + 1)) / 2;
        
        while ((sum - target) % 2 != 0) {
            n++;
            sum += n;
        }
        
        return n;
    }
}
