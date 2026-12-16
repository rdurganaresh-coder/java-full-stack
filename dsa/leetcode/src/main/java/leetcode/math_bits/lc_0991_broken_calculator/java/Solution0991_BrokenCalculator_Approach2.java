package leetcode.math_bits.lc_0991_broken_calculator.java;

// Problem: Broken Calculator
// Approach 2/2: Broken Calculator — Greedy Reverse Simulation in Java
// Source: https://leetcode.com/problems/broken-calculator/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #991 - Broken Calculator (Medium)
 *
 * There is a broken calculator that has the integer startValue on its display initially. In one operation,
 * you can:
 *
 * - multiply the number on display by 2, or
 *
 * - subtract 1 from the number on display.
 *
 * Given two integers startValue and target, return the minimum number of operations needed to display
 * target on the calculator.
 *
 * Example 1:
 *
 * Input: startValue = 2, target = 3
 * Output: 2
 * Explanation: Use double operation and then decrement operation {2 -> 4 -> 3}.
 *
 * Example 2:
 *
 * Input: startValue = 5, target = 8
 * Output: 2
 * Explanation: Use decrement and then double {5 -> 4 -> 8}.
 *
 * Example 3:
 *
 * Input: startValue = 3, target = 10
 * Output: 3
 * Explanation: Use double, decrement and double {3 -> 6 -> 5 -> 10}.
 *
 * Constraints:
 *
 * - 1 <= startValue, target <= 10^9
 */
public class Solution0991_BrokenCalculator_Approach2 {
    public int brokenCalc(int startValue, int target) {
        int c = 0;
        while(target > startValue){
            if(target % 2 == 0){
                target /= 2;
            }
            else{
                target += 1;
            }
            c += 1;
        }
        // agar target equal hogya start ke to no prblm but if chota hogya  to hume extra step chaiye startvalue ko target ke equal karne ko 
        return c+(startValue-target);
    }
}
