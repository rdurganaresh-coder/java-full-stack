package leetcode.stacks_queues.lc_0227_basic_calculator_ii.java;

// Problem: Basic Calculator II
// Approach 3/3: A Simple Solution | Single Pass 
// Source: https://leetcode.com/problems/basic-calculator-ii/

import java.util.*;

//If this solution helped you consider giving it an upvote
/**
 * [PROBLEM STATEMENT]
 * #227 - Basic Calculator II (Medium)
 *
 * Given a string s which represents an expression, evaluate this expression and return its value.
 *
 * The integer division should truncate toward zero.
 *
 * You may assume that the given expression is always valid. All intermediate results will be in the range
 * of [-2^31, 2^31 - 1].
 *
 * Note: You are not allowed to use any built-in function which evaluates strings as mathematical
 * expressions, such as eval().
 *
 * Example 1:
 *
 * Input: s = "3+2*2"
 * Output: 7
 *
 * Example 2:
 *
 * Input: s = " 3/2 "
 * Output: 1
 *
 * Example 3:
 *
 * Input: s = " 3+5 / 2 "
 * Output: 5
 *
 * Constraints:
 *
 * - 1 <= s.length <= 3 * 10^5
 *
 * - s consists of integers and operators ('+', '-', '*', '/') separated by some number of spaces.
 *
 * - s represents a valid expression.
 *
 * - All the integers in the expression are non-negative integers in the range [0, 2^31 - 1].
 *
 * - The answer is guaranteed to fit in a 32-bit integer.
 */
public class Solution0227_BasicCalculatorIi_Approach3 {
    public int calculate(String s) {
        int res = 0, n = 0;
        Stack<Integer> st = new Stack<>();
        s += '+';
        char op = '+';
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == ' ') continue;

            if(Character.isDigit(c)){
                n = n * 10 + (c - '0');
                continue;
            }

            if(op == '+') st.push(n);
            else if(op == '-') st.push(-n);
            else if(op == '*') st.push(st.pop() * n);
            else if(op == '/') st.push(st.pop() / n);

            op = c;
            n = 0;
        }

        for(int i : st){
            res += i;
        }

        return res;
    }
}
