package leetcode.stacks_queues.lc_1006_clumsy_factorial.java;

// Problem: Clumsy Factorial
// Approach 2/3: Factorial Went Rogue and Chose Violence (* / + -)😂
// Source: https://leetcode.com/problems/clumsy-factorial/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1006 - Clumsy Factorial (Medium)
 *
 * The factorial of a positive integer n is the product of all positive integers less than or equal to n.
 *
 * - For example, factorial(10) = 10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1.
 *
 * We make a clumsy factorial using the integers in decreasing order by swapping out the multiply operations
 * for a fixed rotation of operations with multiply '*', divide '/', add '+', and subtract '-' in this
 * order.
 *
 * - For example, clumsy(10) = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1.
 *
 * However, these operations are still applied using the usual order of operations of arithmetic. We do all
 * multiplication and division steps before any addition or subtraction steps, and multiplication and
 * division steps are processed left to right.
 *
 * Additionally, the division that we use is floor division such that 10 * 9 / 8 = 90 / 8 = 11.
 *
 * Given an integer n, return the clumsy factorial of n.
 *
 * Example 1:
 *
 * Input: n = 4
 * Output: 7
 * Explanation: 7 = 4 * 3 / 2 + 1
 *
 * Example 2:
 *
 * Input: n = 10
 * Output: 12
 * Explanation: 12 = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 */
public class Solution1006_ClumsyFactorial_Approach2 {
    public int clumsy(int n) {
        Stack<Integer> stack = new Stack<>();

        stack.push(n);
        int idx = 1;
        for(int i = n-1; i>0; i--){
            if(idx == 1){
                stack.push(stack.pop() * i);
            }
            else if(idx == 2){
                stack.push(stack.pop() / i);
            }
            else if(idx == 3){
                stack.push(i);
            }
            else{
                stack.push(-i);
                idx = 0;
            }
            idx++;
        }
        int ans = 0;
        while(!stack.isEmpty()){
            ans += stack.pop();
        }
        return ans;
    }

}
