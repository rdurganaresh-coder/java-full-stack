package leetcode.dp.lc_0241_different_ways_to_add_parentheses.java;

// Problem: Different Ways to Add Parentheses
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/different-ways-to-add-parentheses/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #241 - Different Ways to Add Parentheses (Medium)
 *
 * Given a string expression of numbers and operators, return all possible results from computing all the
 * different possible ways to group numbers and operators. You may return the answer in any order.
 *
 * The test cases are generated such that the output values fit in a 32-bit integer and the number of
 * different results does not exceed 10^4.
 *
 * Example 1:
 *
 * Input: expression = "2-1-1"
 * Output: [0,2]
 * Explanation:
 * ((2-1)-1) = 0
 * (2-(1-1)) = 2
 *
 * Example 2:
 *
 * Input: expression = "2*3-4*5"
 * Output: [-34,-14,-10,-10,10]
 * Explanation:
 * (2*(3-(4*5))) = -34
 * ((2*3)-(4*5)) = -14
 * ((2*(3-4))*5) = -10
 * (2*((3-4)*5)) = -10
 * (((2*3)-4)*5) = 10
 *
 * Constraints:
 *
 * - 1 <= expression.length <= 20
 *
 * - expression consists of digits and the operator '+', '-', and '*'.
 *
 * - All the integer values in the input expression are in the range [0, 99].
 *
 * - The integer values in the input expression do not have a leading '-' or '+' denoting the sign.
 */
public class Solution0241_DifferentWaysToAddParentheses_Approach2 {

    public List<Integer> diffWaysToCompute(String expression) {
        // Initialize memoization array to store results of subproblems
        List<Integer>[][] memo =
            new ArrayList[expression.length()][expression.length()];
        // Solve for the entire expression
        return computeResults(expression, memo, 0, expression.length() - 1);
    }

    private List<Integer> computeResults(
        String expression,
        List<Integer>[][] memo,
        int start,
        int end
    ) {
        // If result is already memoized, return it
        if (memo[start][end] != null) {
            return memo[start][end];
        }

        List<Integer> results = new ArrayList<>();

        // Base case: single digit
        if (start == end) {
            results.add(expression.charAt(start) - '0');
            return results;
        }

        // Base case: two-digit number
        if (end - start == 1 && Character.isDigit(expression.charAt(start))) {
            int tens = expression.charAt(start) - '0';
            int ones = expression.charAt(end) - '0';
            results.add(10 * tens + ones);
            return results;
        }

        // Recursive case: split the expression at each operator
        for (int i = start; i <= end; i++) {
            char currentChar = expression.charAt(i);
            if (Character.isDigit(currentChar)) {
                continue;
            }

            List<Integer> leftResults = computeResults(
                expression,
                memo,
                start,
                i - 1
            );
            List<Integer> rightResults = computeResults(
                expression,
                memo,
                i + 1,
                end
            );

            // Combine results from left and right subexpressions
            for (int leftValue : leftResults) {
                for (int rightValue : rightResults) {
                    switch (currentChar) {
                        case '+':
                            results.add(leftValue + rightValue);
                            break;
                        case '-':
                            results.add(leftValue - rightValue);
                            break;
                        case '*':
                            results.add(leftValue * rightValue);
                            break;
                    }
                }
            }
        }

        // Memoize the result for this subproblem
        memo[start][end] = results;

        return results;
    }
}
